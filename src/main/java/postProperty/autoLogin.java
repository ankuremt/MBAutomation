package postProperty;

import base.TestBase;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class autoLogin extends TestBase{

	// Method to send a GET request and return the response URL
	public String getUrl() {
		String Ip= prop.getProperty("ip");
		String baseUrl = "http://" + Ip + "/restservices/userinfo/autologinUrl";
		String userEmail = "sudhiragent%40mailinator.com";
		String redirectUrl = ""; // Empty redirect URL
		int expiryDays = 3;
		String cleanUrl = "";

		// Construct the URL to make the API request
		String url = baseUrl + "?useremail=" + userEmail + "&redirecturl=" + redirectUrl + "&expirydays=" + expiryDays;

		// Send GET request using RestAssured and get the response
		Response response = RestAssured.given().when().get(url); // Make the GET request to the URL

		// Get the response body as a string
		String responseBody = response.getBody().asString();

		// Clean up the response string (remove any quotes and extra spaces)
		cleanUrl = responseBody.trim().replace("\"", "");

		// Log the extracted clean URL for debugging
		System.out.println("Extracted URL: " + cleanUrl);

		// Return the clean URL
		return cleanUrl;
	}

}
