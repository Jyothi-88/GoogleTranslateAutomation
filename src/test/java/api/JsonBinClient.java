package api;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.io.IOException;

public class JsonBinClient {

    private static final String API_URL =
            "https://api.jsonbin.io/v3/b/67a8329bad19ca34f8fc9ae7";

    public String getJsonData() throws IOException, InterruptedException {

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString(
                java.nio.charset.StandardCharsets.UTF_8
)
        );

        if (response.statusCode() != 200) {
            throw new RuntimeException(
                    "API request failed. Status code: " + response.statusCode()
            );
        }

        System.out.println("API Status Code: " + response.statusCode());
        System.out.println("API Response: " + response.body());
       /* System.out.println(
                "Hindi Unicode Check: "
                        + response.body().contains("नमस्कार")
        );
        System.out.println(
        "API Response UTF-8: "
                + new String(
                        response.body().getBytes(
                                java.nio.charset.StandardCharsets.UTF_8
                        ),
                        java.nio.charset.StandardCharsets.UTF_8
                )
);*/

        return response.body();
    }
}
