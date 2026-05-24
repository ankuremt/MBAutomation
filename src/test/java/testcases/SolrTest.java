package testcases;

import utils.SolrUtils;

public class SolrTest {
    public static void main(String[] args) {
        try {
            // Example usage of SolrUtils
            String response = SolrUtils.querySolr("Property");

            System.out.println("=== Solr Response ===");
            System.out.println(response);

        } catch (Exception e) {
            System.err.println("Failed to query Solr: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
