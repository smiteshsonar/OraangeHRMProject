package OrangeHRM.Test;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseClass;
import Pages.HomePage;
import Pages.LoginPage;
import Utilities.DataProviders;
import Utilities.ExtentManager;

public class HomePageTest extends BaseClass {

	private LoginPage loginPage;
	private HomePage homePage;
	
	@BeforeMethod
	public void setupPages() throws IOException {
		loginPage = new LoginPage(getDriver());
		homePage = new HomePage(getDriver());
	}
	
	@Test(dataProvider="invalidLoginData", dataProviderClass=DataProviders.class)
	public void verifyOrangeHRMLogo(String username, String password) {
		//ExtentManager.startTest("VALID HOMEPAGE LOGO TEST"); ->This jhas been implementd in TestListener class

		ExtentManager.logStep("Navigating to Login page entering username and password");

		loginPage.login(username, password);
		
		ExtentManager.logStep("Verifying LOGO is visible or not");

		Assert.assertTrue(homePage.verifyOrangeHRMLogo(), "Logo is not available");
		
		ExtentManager.logStep("Validation successful");

		ExtentManager.logStep("Logged out successfully");

	}
}
