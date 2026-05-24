package utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import base.TestBase;

public class ContactFetchOTPNew1 extends TestBase {

	
	    private static final String BASE_URI = "https://apistg.magicbricks.com";
	    private static final String ENDPOINT = "/bricks/stagingotp.html";

	    private static final int MAX_RETRIES = 3;
	    private static final long RETRY_WAIT_MS = 500;

	    static {
	        RestAssured.useRelaxedHTTPSValidation();

	        RestAssured.config = RestAssured.config()
	            .httpClient(
	                io.restassured.config.HttpClientConfig.httpClientConfig()
	                    .setParam("http.connection.timeout", 1500)
	                    .setParam("http.socket.timeout", 1500)
	                    .setParam("http.connection-manager.timeout", 1500)
	            );
	    }

	    /**
	     * Fetch OTP with retry (parallel-safe)
	     */
	    public static String getOtp(String mobileNumber) {

	        for (int attempt = 1; attempt <= MAX_RETRIES; attempt++) {

	            String otp = fetchOnce(mobileNumber);

	            if (otp != null && !otp.isBlank()) {
	            	System.out.println("OTP fetched for mobileNumber " + otp);
	                System.out.println("OTP fetched on attempt " + attempt);
	                return otp;
	            }

	            System.out.println("OTP not available, retry " + attempt);

	            sleep(RETRY_WAIT_MS);
	        }

	        return null;
	    }

	    private static String fetchOnce(String mobileNumber) {
	        try {
	            Response response = RestAssured.given()
	                    .baseUri(BASE_URI)
	                    .queryParam("mobile", mobileNumber)
	                    .get(ENDPOINT)
	                    .andReturn();

	            if (response.getStatusCode() != 200) {
	                return null;
	            }

	            return extractOtp(response);

	        } catch (Exception e) {
	            System.err.println("OTP fetch error: " + e.getMessage());
	            return null;
	        }
	    }

	    private static String extractOtp(Response response) {
	        String raw = response.jsonPath().getString("exfield2");
	        if (raw == null || raw.isBlank()) return null;

	        return raw.replace("[", "")
	                  .replace("]", "")
	                  .replace("\"", "")
	                  .trim();
	    }

	    private static void sleep(long millis) {
	        try {
	            Thread.sleep(millis);
	        } catch (InterruptedException e) {
	            Thread.currentThread().interrupt();
	        }
	    }
	}

	