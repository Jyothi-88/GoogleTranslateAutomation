
package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import pages.GoogleTranslatePage;

public class GoogleTranslateInspectionTest {

    @Test
    public void inspectGoogleTranslatePage() throws InterruptedException {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-gpu");
        options.addArguments("--no-first-run");
        options.addArguments("--no-default-browser-check");

        options.setPageLoadStrategy(
                org.openqa.selenium.PageLoadStrategy.EAGER
        );

        WebDriver driver = new ChromeDriver(options);

        try {
            GoogleTranslatePage page =
                    new GoogleTranslatePage(driver);

            page.openPage();

            System.out.println("Current URL: " + driver.getCurrentUrl());
            System.out.println("Page Title: " + driver.getTitle());
            System.out.println("Page Source Length: " + driver.getPageSource().length());

            System.out.println(
                    "Source Text Field Count: "
                            + driver.findElements(
                                    By.xpath("//textarea[@aria-label='Source text']")
                            ).size()
            );

            System.out.println(
                    "Source Text Field Visible: "
                            + driver.findElement(
                                    By.xpath("//textarea[@aria-label='Source text']")
                            ).isDisplayed()
            );

            page.enterText("como estas");

            Thread.sleep(7000);

            System.out.println("Entered Text: " + page.getInputText());

            page.inspectLanguageElements();

            String detectedLanguage = page.getDetectedLanguage();

            System.out.println("Detected Language: " + detectedLanguage);

        } finally {
            driver.quit();
        }
    }
}
