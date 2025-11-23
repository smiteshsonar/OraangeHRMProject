package OrangeHRM.Test;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Base.BaseClass;
import Pages.HomePage;
import Pages.LoginPage;
import Utilities.DataProviders;
import Utilities.ExtentManager;

public class LoginPageTest extends BaseClass {
	
	private LoginPage loginPage;
	private HomePage homePage;
	
	@BeforeMethod
	public void setupPages() throws IOException {
		loginPage = new LoginPage(getDriver());
		homePage = new HomePage(getDriver());
	}
	
	@Test(dataProvider="validLoginData", dataProviderClass=DataProvider.class)
	public void verifyValidLogin(String userName, String password) {
		
	//	ExtentManager.startTest("VALID LOGIN TEST"); -> This has been implementd in TestListener class
		ExtentManager.logStep("Navigating to Login page entering username and password");
		
		loginPage.login(userName, password);
		
		ExtentManager.logStep("Verifying navigation tab is visible or not");

		Assert.assertTrue(homePage.isAdminTabVisible(), "Admin Tab should be visible after login");
//		Assert.assertEquals(homePage.isAdminTabVisible(), false);

		homePage.logout();
		
		ExtentManager.logStep("Validation successful");

		ExtentManager.logStep("Logged out successfully");
		staticWait(5);
	}
	
	@Test(dataProvider="invalidLoginData", dataProviderClass=DataProviders.class)
	public void inValidLogin(String userName, String password) {
		ExtentManager.startTest("INVALID LOGIN TEST");

		ExtentManager.logStep("Navigating to Login page entering username and password");

		loginPage.login(userName, password);
		
		String expectedErrorMessage = "Invalid credentials";
		Assert.assertTrue(loginPage.verifyErrorMessage(expectedErrorMessage), "Test Failed! Invalid error message");
		
		ExtentManager.logStep("Validation successful");
		ExtentManager.logStep("Logged out successfully");

	}
}
