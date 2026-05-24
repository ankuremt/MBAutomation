package utils;

import static io.restassured.RestAssured.given;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class SolrUtils {

    public static String querySolr(String coreName) {
        try {
            String baseUrl = ConfigReader.getProperty("solr.url"); 
            RestAssured.baseURI = baseUrl;

            // Ensure params are encoded properly

            Response response = given()
                    .relaxedHTTPSValidation()
                    .queryParam("q", "*:*")
                    .queryParam("rows", 10)
                    .queryParam("fl", "id,url")
                    .queryParam("wt","csv")
                    .when()
                    .get("/" + coreName + "/select")
                    .then()
                    .statusCode(200)
                    .extract()
                    .response();


            return response.asString();

        } catch (Exception e) 
        {
            throw new RuntimeException("Error while querying Solr: " + e.getMessage(), e);
        }
    }
    
 // Generic extractor
    public static Object extractField(String response, String jsonPath) {
        JsonPath js = new JsonPath(response);
        return js.get(jsonPath);
    }
}

/*
//Selenium usage
ElementUtils.clickElement(driver, By.id("submitBtn"));



*/