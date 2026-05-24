package utils;

import static io.restassured.RestAssured.given;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.*;

public class SolrUtilsUpdated {

    public static List<Map<String, String>> querySolr(String coreName, String params) {
        try {
            String baseUrl = ConfigReader.getProperty("solr.url");
            RestAssured.baseURI = baseUrl;

            // Replace invalid "q=:" with "q=*:*"
            if (params.contains("q=:")) {
                params = params.replace("q=:", "q=*:*");
            }

            // Make request
            Response response = given()
                    .relaxedHTTPSValidation()
                    .queryParams(convertParams(params))
                    .queryParam("fl", "id,url")   // only id + url
                    .queryParam("wt", "csv")      // CSV response
                    .when()
                    .get("/" + coreName + "/select");

            String solrUrl = baseUrl + "/" + coreName + "/select?" + params + "&fl=id,url&wt=csv";
            System.out.println("🔗 Solr Request URL: " + solrUrl);
            System.out.println("🔎 Status Code: " + response.statusCode());

            String body = response.asString();
            if (response.statusCode() != 200) {
                System.out.println("❌ Error Response Body:\n" + body);
                return Collections.emptyList();
            }

            // Parse CSV into List<Map<String,String>>
            List<Map<String, String>> results = parseCsv(body);

            // Debug print
            results.forEach(row -> System.out.println("✅ Row: " + row));

            return results;

        } catch (Exception e) {
            throw new RuntimeException("Error while querying Solr: " + e.getMessage(), e);
        }
    }

    // Convert param string like "q=*:*&rows=5" → Map
    private static Map<String, String> convertParams(String params) {
        Map<String, String> map = new HashMap<>();
        if (params != null && !params.trim().isEmpty()) {
            for (String param : params.split("&")) {
                String[] kv = param.split("=", 2);
                if (kv.length == 2) {
                    map.put(kv[0], kv[1]);
                }
            }
        }
        return map;
    }

    // CSV Parser → List<Map<String,String>>
    private static List<Map<String, String>> parseCsv(String csv) {
        List<Map<String, String>> result = new ArrayList<>();
        String[] lines = csv.split("\\r?\\n");

        if (lines.length < 2) return result; // no data

        String[] headers = lines[0].split(",");

        for (int i = 1; i < lines.length; i++) {
            if (lines[i].trim().isEmpty()) continue;
            String[] values = lines[i].split(",");
            Map<String, String> row = new HashMap<>();
            for (int j = 0; j < headers.length && j < values.length; j++) {
                row.put(headers[j].trim(), values[j].trim());
            }
            result.add(row);
        }
        return result;
    }
}
