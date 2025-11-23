package Pages;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import ActionDriver.ActionDriver;
import Base.BaseClass;

public class HomePage {

	private ActionDriver actionDriver;

	//Locators: By using By class
	private By adminTab = By.xpath("//span[text()='Admin']");
	private By userIdButton = By.className("oxd-userdropdown-name");
	private By logoutButton = By.xpath("//a[text()='Logout']");
	private By orangeHRMLogo = By.xpath("//div[@class='oxd-brand-banner']/img");
	
	//Initializing the ActionDriver object by passing WebDriver instance
	/*public HomePage(WebDriver driver) throws IOException {
		this.actionDriver = new ActionDriver(driver);
	}*/
	
	public HomePage(WebDriver driver) {
		this.actionDriver = BaseClass.getActionDriver();
}
	
	//method to verify is admin tab is visible
	public boolean isAdminTabVisible() {
		return actionDriver.isDisplayed(adminTab);
	}
	
	//METHOD TO VERIFY OrangeHRM LOGO
	public boolean verifyOrangeHRMLogo() {
		return actionDriver.isDisplayed(orangeHRMLogo);
	}
	
	//method to perform logout operation
	public void logout() {
		actionDriver.click(userIdButton);
		actionDriver.click(logoutButton);
	}
}
