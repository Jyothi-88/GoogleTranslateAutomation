
package tests;

import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import utils.ScreenshotUtil;

public class ScreenshotUtilTest {

    @Test
    public void verifyScreenshotCapture() throws Exception {

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--disable-extensions");
        options.addArguments("--disable-gpu");
        options.addArguments("--no-first-run");
        options.addArguments("--no-default-browser-check");

        options.setPageLoadStrategy(
        org.openqa.selenium.PageLoadStrategy.EAGER
);

WebDriver driver = new ChromeDriver(options);
driver.manage().timeouts().pageLoadTimeout(
        java.time.Duration.ofSeconds(15)
);

        try {
            driver.get("about:blank");

            ScreenshotUtil.captureScreenshot(
                    driver,
                    "ScreenshotUtilityTest"
            );

        } finally {
            driver.quit();
        }
    }
}
