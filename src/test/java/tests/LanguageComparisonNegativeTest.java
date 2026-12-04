
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LanguageComparisonNegativeTest {

    @Test
    public void verifyLanguageMismatchIsDetected() {

        String expectedLanguage = "Spanish";
        String actualLanguage = "English";

        boolean isMatch = actualLanguage.equalsIgnoreCase(
                expectedLanguage
        );

        System.out.println("Expected Language: " + expectedLanguage);
        System.out.println("Actual Language: " + actualLanguage);
        System.out.println("Test Result: " + (isMatch ? "PASS" : "FAIL"));

        Assert.assertFalse(
                isMatch,
                "Framework should identify a language mismatch."
        );
    }
}
