package tests;

import api.JsonBinClient;
import api.JsonBinDataReader;
import models.TranslationData;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class JsonBinApiTest {

    @Test
    public void verifyJsonBinData() throws Exception {

        // Step 1: Fetch live API response
        JsonBinClient apiClient = new JsonBinClient();

        String response = apiClient.getJsonData();

        // Step 2: Parse JSON response
        JsonBinDataReader reader = new JsonBinDataReader();

        List<TranslationData> records =
                reader.parseJson(response);

        // Step 3: Validate records
        Assert.assertNotNull(records, "Records should not be null");
        Assert.assertFalse(records.isEmpty(),
                "API should return at least one record");

        // Step 4: Display dynamic test data
        for (TranslationData data : records) {

            Assert.assertNotNull(data.getText(),
                    "Input text should not be null");

            Assert.assertNotNull(data.getLanguage(),
                    "Expected language should not be null");

            System.out.println("Input Text: " + data.getText());
            System.out.println("Expected Language: " + data.getLanguage());
            System.out.println("---------------------------");
        }
    }
}
