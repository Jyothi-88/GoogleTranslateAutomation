
package tests;

import api.JsonBinClient;
import api.JsonBinDataReader;
import models.TranslationData;
import pages.GoogleTranslatePage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.List;
import utils.ScreenshotUtil;

public class GoogleTranslateLanguageDetectionTest {

    @Test
    public void verifyLanguageDetectionUsingDynamicApiData()
            throws Exception {

        // Step 1: Fetch test data from JSONBin API
        JsonBinClient apiClient = new JsonBinClient();

        String response = apiClient.getJsonData();

        // Step 2: Parse JSON response
        JsonBinDataReader dataReader = new JsonBinDataReader();

        List<TranslationData> records =
                dataReader.parseJson(response);

        if (records == null || records.isEmpty()) {
            throw new AssertionError(
                    "No test data available from JSONBin API"
            );
        }

        // Step 3: Configure Chrome
        ChromeOptions options = new ChromeOptions();

        options.addArguments("--disable-extensions");
        options.addArguments("--disable-gpu");
        options.addArguments("--no-first-run");
        options.addArguments("--no-default-browser-check");

        options.setPageLoadStrategy(
                org.openqa.selenium.PageLoadStrategy.EAGER
        );

        WebDriver driver = new ChromeDriver(options);

        SoftAssert softAssert = new SoftAssert();

        try {

            // Step 4: Open Google Translate
            GoogleTranslatePage page =
                    new GoogleTranslatePage(driver);

            page.openPage();

            // Step 5: Execute test for every API record
            for (TranslationData data : records) {

                String inputText = data.getText();
               /* System.out.println(
        "API Input Unicode: "
                + inputText.codePoints()
                        .mapToObj(cp -> String.format("U+%04X", cp))
                        .collect(java.util.stream.Collectors.joining(" "))
);*/
                String expectedLanguage = data.getLanguage();

                System.out.println("\n--------------------------------");
                System.out.println("Input Text: " + inputText);
                System.out.println(
                        "Expected Language: " + expectedLanguage
                );

                String actualLanguage = "NOT DETECTED";

                try {

                    page.enterText(inputText);

                    System.out.println(
                            "UI Input Value: " + page.getInputText()
                    );

                 /*   System.out.println(
        "UI Unicode: "
                + page.getInputText()
                        .codePoints()
                        .mapToObj(cp -> String.format("U+%04X", cp))
                        .collect(java.util.stream.Collectors.joining(" "))
);*/

                    //page.inspectLanguageElements();

                    String detectedLabel =
                            page.waitForExpectedLanguage(expectedLanguage);

                    actualLanguage = detectedLabel
                            .replace(" - Detected", "")
                            .trim();

                } catch (TimeoutException e) {

    System.out.println("Language detection timed out.");

    ScreenshotUtil.captureScreenshot(
            driver,
            "LanguageDetectionFailure_" + expectedLanguage
    );

} 

                System.out.println(
                        "Actual Language: " + actualLanguage
                );

                boolean isMatch =
                        actualLanguage.equalsIgnoreCase(expectedLanguage);
                ScreenshotUtil.captureScreenshot(
        driver,
        "LanguageDetection_" + expectedLanguage
);

                System.out.println(
                        "Test Result: " + (isMatch ? "PASS" : "FAIL")
                );

                if (!isMatch) {

    ScreenshotUtil.captureScreenshot(
            driver,
            "LanguageMismatch_" + expectedLanguage
    );
}

                softAssert.assertTrue(
                        isMatch,
                        "Language mismatch for input: " + inputText
                                + ". Expected: " + expectedLanguage
                                + ", Actual: " + actualLanguage
                );
            }

            // Step 6: Report all assertion failures together
            softAssert.assertAll();

        } finally {

            // Step 7: Close browser
            driver.quit();
        }
    }
}
