package internship;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.time.Duration;
import java.util.StringJoiner;

public class InternshipSearch {
    private static final HttpClient CLIENT = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    public static String searchJson(requestQuery query) throws IOException, InterruptedException {
        URI uri = URI.create(encodeQueryString(query.getapiurlform()));
        HttpRequest request = HttpRequest.newBuilder(uri)
                .timeout(Duration.ofSeconds(20))
                .header("Accept", "application/json")
                .GET()
                .build();
        HttpResponse<String> response =
                CLIENT.send(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        int status = response.statusCode();
        if (status < 200 || status >= 300) {
            throw new IOException("Request failed with HTTP " + status + ": " + response.body());
        }
        return response.body();
    }

    // Drops empty / "null" parameters and URL-encodes the values.
    private static String encodeQueryString(String rawUrl) {
        int q = rawUrl.indexOf('?');
        if (q < 0) {
            return rawUrl;
        }
        String base = rawUrl.substring(0, q);
        StringJoiner params = new StringJoiner("&");
        for (String pair : rawUrl.substring(q + 1).split("&")) {
            int eq = pair.indexOf('=');
            if (eq < 0) {
                continue;
            }
            String key = pair.substring(0, eq);
            String value = pair.substring(eq + 1);
            if (value.isEmpty() || value.equals("null")) {
                continue;
            }
            params.add(key + "=" + URLEncoder.encode(value, StandardCharsets.UTF_8));
        }
        return base + "?" + params;
    }

    public static void main(String[] args) throws Exception {
        requestQuery query = new QueryInputHandler().readQuery();
        String json = searchJson(query);
        String pretty = ResultFormatter.prettyPrint(json);
        System.out.println(pretty);

        Path saved = ResultFormatter.saveToFile(pretty, "internship_results");
        System.out.println("\nSaved to " + saved.toAbsolutePath());
    }
}
