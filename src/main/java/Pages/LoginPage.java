package Pages;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import ActionDriver.ActionDriver;
import Base.BaseClass;

public class LoginPage {
	
	private ActionDriver actionDriver;
	
	//Locators: By using By class
	private By userNameField = By.name("username");
	private By passwordField = By.name("password");
	private By loginButton = By.xpath("//button[@type='submit']");
	private By errMsg = By.xpath("//p[text()='Invalid credentials']");
	
	//Initializing the ActionDriver object by passing WebDriver instance
	/*public LoginPage(WebDriver driver) throws IOException {
		this.actionDriver = new ActionDriver(driver);
	}*/
	
	public LoginPage(WebDriver driver) {
			this.actionDriver = BaseClass.getActionDriver();
	}
	
	//Methods to perform login
	public void login(String username, String password) {
		actionDriver.enterText(userNameField, username);
		actionDriver.enterText(passwordField, password);
		actionDriver.click(loginButton);
	}
	
	//method to check if error msg is displayed
	public boolean isErrorMsgDisplayed() {
		return actionDriver.isDisplayed(errMsg);
	}
	
	// method to get the error msg text
	public String getErrorMsg() {
		return actionDriver.getText(errMsg);
	}
	
	// verify is error msg is correct
	public boolean verifyErrorMessage(String expectedError) {
		return actionDriver.compareText(errMsg, expectedError);
	}
}
