package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class GoogleTranslatePage {

    private WebDriver driver;
    private WebDriverWait wait;

    private final String URL =
            "https://translate.google.com/?utm_source=chatgpt.com&sl=auto&tl=en&op=translate";

    // Input text locator
    private final By inputText =
            By.xpath("//textarea[@aria-label='Source text']");

    public GoogleTranslatePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void openPage() {
        driver.get(URL);
    }


public void enterText(String text) {

    WebElement input = wait.until(
            ExpectedConditions.visibilityOfElementLocated(inputText)
    );

    // Clear previous input
    input.clear();

    // Enter new input
    input.sendKeys(text);

    // Verify entered text
    wait.until(driver ->
            text.equals(input.getAttribute("value"))
    );
}


    public String getInputText() {

        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(inputText)
        );

        return input.getAttribute("value");
    }

public void printPageDetails() {

    System.out.println("Page Title: " + driver.getTitle());

    System.out.println("Current URL: " + driver.getCurrentUrl());

    System.out.println("Page Source contains English: "
            + driver.getPageSource().contains("English"));

    System.out.println("Page Source contains Spanish: "
            + driver.getPageSource().contains("Spanish"));

    System.out.println("Page Source contains Hindi: "
             + driver.getPageSource().contains("Hindi"));
}

public void inspectLanguageElements() {
    System.out.println("----- LANGUAGE ELEMENTS AFTER INPUT -----");

    var elements = driver.findElements(
            By.xpath("//*[@role='button' or @role='tab']")
    );

    for (WebElement element : elements) {
        String text = element.getText();
        String ariaLabel = element.getAttribute("aria-label");

        System.out.println(
                "Text: [" + text + "] | Aria-label: [" + ariaLabel + "]"
        );
    }
}


public String getDetectedLanguage() {

    return wait.until(driver -> {

        var elements = driver.findElements(
                By.xpath("//*[contains(text(),'Detected')]")
        );

        for (WebElement element : elements) {

            if (element.isDisplayed()) {

                String text = element.getText();

                if (text != null && text.contains("Detected")) {
                    return text;
                }
            }
        }

        return null;
    });
}




public String waitForExpectedLanguage(String expectedLanguage) {

    return wait.until(driver -> {

        var elements = driver.findElements(
                By.xpath("//*[contains(text(),'Detected')]")
        );

        for (WebElement element : elements) {

            try {
                if (element.isDisplayed()) {

                    String actualLanguage = element.getText();

                    if (actualLanguage != null
                            && actualLanguage.contains("Detected")
                            && actualLanguage.replace(" - Detected", "")
                                             .trim()
                                             .equalsIgnoreCase(expectedLanguage)) {

                        return actualLanguage;
                    }
                }

            } catch (org.openqa.selenium.StaleElementReferenceException e) {
                // Retry when Google Translate refreshes the element.
            }
        }

        return null;
    });
}



public String waitForDetectedLanguageChange(String previousLanguage) {

    return wait.until(driver -> {

        var elements = driver.findElements(
                By.xpath("//*[contains(text(),'Detected')]")
        );

        for (WebElement element : elements) {

            if (element.isDisplayed()) {

                String currentLanguage = element.getText();

                if (currentLanguage != null
                        && currentLanguage.contains("Detected")
                        && !currentLanguage.equals(previousLanguage)) {

                    return currentLanguage;
                }
            }
        }

        return null;
    });
}



}
