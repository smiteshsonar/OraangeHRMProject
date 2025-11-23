package OrangeHRM.Test;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utilities.APIUtility;
import Utilities.ExtentManager;
import Utilities.RetryAnalyzer;
import io.restassured.response.Response;


public class APITest {

	@Test
	public void verifyGetUserApi() {
		
		SoftAssert softAssert = new SoftAssert();
		
		
		//Step1: Define api endpoint
		String endPoint = "https://jsonplaceholder.typicode.com/users/1";
		
		ExtentManager.logStep("API Endpoint: "+endPoint);
		
		//Step 2: send GET Request
		ExtentManager.logStep("Sending GET request to the API");
		Response response = APIUtility.sendGetRequest(endPoint);
		
		//Step 3: validate status code
		ExtentManager.logStep("Validaing API response Status code");
		boolean isStatusCodeValid = APIUtility.validateStatusCode(response, 200);
		
		softAssert.assertTrue(isStatusCodeValid, "Status code is not as expected");
		
		if(isStatusCodeValid) {
			ExtentManager.logStepValidationForAPI("Status code validation is Passed!");
		}
		else {
			
			ExtentManager.logFailureAPI("Status code validation failed!");
		}
		
		
		//Step 4: validate username
		ExtentManager.logStep("Validating response body for username ");
		String userName  = APIUtility.getJsonValue(response, "username");
		boolean isUserNameValid = "Bret".equals(userName);
		
		softAssert.assertTrue(isUserNameValid, "Username is not valid");
		
		if(isUserNameValid) {
			ExtentManager.logStepValidationForAPI("Username validation Passed!");
		}
		else {
			ExtentManager.logFailureAPI("Username validation failed!");
		}
		
		//Step 4: validate email
		ExtentManager.logStep("Validating response body for email ");
		String userEmail  = APIUtility.getJsonValue(response, "email");
		boolean isEmailValid = "Sincere@april.biz".equals(userEmail);
		
		softAssert.assertTrue(isEmailValid, "Email is not valid");
		
		if(isUserNameValid) {
			ExtentManager.logStepValidationForAPI("Email validation Passed!");
		}
		else {
			ExtentManager.logFailureAPI("Email validation failed!");
		}
		
		softAssert.assertAll();
	}
}
