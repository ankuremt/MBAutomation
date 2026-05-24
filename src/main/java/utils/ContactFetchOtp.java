package utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

import base.TestBase;

public class ContactFetchOtp extends TestBase  {
	
    public static void main(String[] args) {

        // Correct base URI (matches browser endpoint)
        RestAssured.baseURI = "https://apistg.magicbricks.com";

        // Allow HTTPS calls in corporate/Zscaler environment
        RestAssured.useRelaxedHTTPSValidation();

        // Call the correct API endpoint with correct param
        Response response = given()
                .queryParam("mobile", "9560081816")     // FIXED PARAM
                .when()
                .get("/bricks/stagingotp.html")         // FIXED PATH
                .then()
                .statusCode(200)                        // EXPECTED STATUS
                .extract()
                .response();

        // Extract OTP from exfield2
        String otp = response.jsonPath().getString("exfield2");

        if (otp != null) {
            otp = otp.replaceAll("[\\[\\]\\s\"]", "").trim();
            System.out.println("Extracted OTP: " + otp);
        } else {
            System.out.println("exfield2 not found in response!");
            
        }
        
    }
}




