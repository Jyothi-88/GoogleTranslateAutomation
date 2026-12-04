package api;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import models.TranslationData;

import java.util.ArrayList;
import java.util.List;

public class JsonBinDataReader {

    public List<TranslationData> parseJson(String jsonResponse)
            throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        JsonNode rootNode = mapper.readTree(jsonResponse);

        JsonNode recordsNode = rootNode.get("record");

        if (recordsNode == null || !recordsNode.isArray()) {
            throw new IllegalArgumentException(
                    "Invalid API response: record array not found"
            );
        }

        List<TranslationData> testData = new ArrayList<>();

        for (JsonNode record : recordsNode) {

            TranslationData data =
                    mapper.treeToValue(record, TranslationData.class);

            testData.add(data);
        }

        System.out.println("Total records fetched: " + testData.size());

        return testData;
    }
}
