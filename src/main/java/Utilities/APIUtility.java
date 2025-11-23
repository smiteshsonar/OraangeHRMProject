package Utilities;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class APIUtility {

	//Method to send the GET Request
	public static Response sendGetRequest(String endPoint) {
		return RestAssured.get(endPoint);
				
	}
	
	//Method to send POST request
	public static void sendPostRequest(String endPoint, String payload) {
		RestAssured.given().header("content-Type", "application-/json")
							.body(payload)
							.post();
	}
	
	//Method to validate the response status
	public static boolean validateStatusCode(Response response, int statusCode){
		return response.getStatusCode() == statusCode;
	}
	
	//Method to extract value from json response
	public static String getJsonValue(Response response, String value) {
		return response.jsonPath().getString(value);
	}
}
