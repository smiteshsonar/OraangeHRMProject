package ActionDriver;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Base.BaseClass;
import Utilities.ExtentManager;

public class ActionDriver {
	
	private WebDriver driver;
	private WebDriverWait wait;
	private Properties prop;
	public static Logger logger = BaseClass.logger;
	
	public ActionDriver(WebDriver driver) throws IOException {
		this.driver=driver;

		int wait = Integer.parseInt(BaseClass.getProp().getProperty("explicitWait"));
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(wait));
		logger.info("Web Driver instance is created");

	}
	
	
	// Method to click an element
	public void click(By by) {
		
		String elementDescription = getElementDescription(by);
		try {
			
			applyBorder(by, "green");
			
			waitForElementToBeClickable(by);
			driver.findElement(by).click();
			
			ExtentManager.logStep("Clicked an element: "+elementDescription);
			
			logger.info("Element is clicked"+elementDescription);
		} catch (Exception e) {
			
			applyBorder(by, "red");

			logger.error("Unable to click an element: "+e.getMessage());
			ExtentManager.logFailure(BaseClass.getDriver(), "unable to click element", elementDescription+"_unable to click");

		}
	}
	
	//Method to enter text into field
	public void enterText(By by, String value) {
		try {
			
			applyBorder(by, "green");

			waitForElementToBeVisible(by);
//			driver.findElement(by).clear();
//			driver.findElement(by).sendKeys(value);
			WebElement element = driver.findElement(by);
			element.clear();
			element.sendKeys(value);
			logger.info("Text is enteredon "+getElementDescription(by)+" "+value);

		} catch (Exception e) {
			
			applyBorder(by, "red");

			logger.error("Unable to enter the value in input box "+e.getMessage());
		}
	}
	
	// method to get text from input field
	public String getText(By by) {
		try {
			
			applyBorder(by, "green");

			waitForElementToBeVisible(by);
			return driver.findElement(by).getText();
		} catch (Exception e) {
			
			applyBorder(by, "red");

			logger.error("Unable to get text: "+e.getMessage());
			return "";
		}
	}
	
	// to compare two texts
	public boolean compareText(By by, String expectedText) {
		try {
			waitForElementToBeVisible(by);
			String actualText = driver.findElement(by).getText();
			
			if(expectedText.equals(actualText)) {
				
				applyBorder(by, "green");

				logger.info("Texts are matching: "+actualText+" equals "+expectedText);
				
				ExtentManager.logStepWithScreenshot(BaseClass.getDriver(), "Compare Text", "Test verified successfully! "+actualText+" equals "+expectedText);
				return true;
			}
			else {
				applyBorder(by, "red");

				logger.error("Texts are not matching: "+actualText+" not equals "+expectedText);
				
				ExtentManager.logFailure(BaseClass.getDriver(), "Text Comparison Failed!", "Test verified unsuccessfully! "+actualText+" not equals to "+expectedText);

				return false;
			}
		} catch (Exception e) {
			applyBorder(by, "red");

			logger.error("Unable to compare texts: "+e.getMessage());
		}
		return false;
	}
	
	// method to check if an element is displayed
//	public boolean isDisplayed(By by) {
//		try {
//			waitForElementToBeVisible(by);
//			boolean isDisplayed = driver.findElement(by).isDisplayed();
//			if(isDisplayed) {
//				System.out.println("Element is visible: ");
//				return isDisplayed;
//			}
//			else {
//				return isDisplayed;
//			}
//		} catch (Exception e) {
//			System.out.println("Element is not displayed: "+e.getMessage());
//			return false;
//		}
//	}
	
	
	// simplified isDisplayed() method
	public boolean isDisplayed(By by) {
		try {
			
			applyBorder(by, "green");

			waitForElementToBeVisible(by);
			logger.info("Element is displayed"+getElementDescription(by));
			ExtentManager.logStep("Element is displayed "+getElementDescription(by));
			ExtentManager.logStepWithScreenshot(BaseClass.getDriver(), "Element is displayed", "Element is displayed: "+getElementDescription(by));
			
			return driver.findElement(by).isDisplayed();
		} catch (Exception e) {
			
			applyBorder(by, "red");

			logger.error("Element is not displayed: "+e.getMessage());
			ExtentManager.logFailure(BaseClass.getDriver(), "Element is not displayed", "Element is not displayed"+getElementDescription(by));

			
			return false;
		}
	}
	
	// scroll to an element
	public void scrollToAnElement(By by) {
		try {
			
			applyBorder(by, "green");

			JavascriptExecutor js =(JavascriptExecutor) driver;
			WebElement element = driver.findElement(by);
			js.executeScript("arguments[0], scrollIntoView(true);", element);
		} catch (Exception e) {
			
			applyBorder(by, "red");

			logger.error("Unable to locate element: "+e.getMessage());
		}
	}
	
	// wait for element to be clickable
	private void waitForElementToBeClickable(By by) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(by));
		} catch (Exception e) {
			System.out.println("Element is not clickable "+e.getMessage());
		}
	}
	
	// wait for element to be visible
	private void waitForElementToBeVisible(By by) {
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(by));
		} catch (Exception e) {
			System.out.println("Element is not visible "+e.getMessage());
		}
		
		
	}
	
	public String getElementDescription(By locator) {
		// check for  null driver or locator to avoid NullPointer Exception 
		if(driver==null)
			return "driver is null";
		if(locator==null)
			return "locator is null";
		
		try {
			//find the element using the locator
			WebElement element = driver.findElement(locator);
			
			//get element attributes
			String name = element.getDomAttribute("name");
			String id = element.getDomAttribute("id");
			String text = element.getText();
			String className = element.getDomAttribute("class");
			String placeHolder = element.getDomAttribute("placeholder");
			
			
			//return description based on element attribute
			if(isNotEmpty(name)) {
				return "Element with name: "+name;
			}
			else if(isNotEmpty(id)) {
				return "Element with id: "+id;
			}
			else if(isNotEmpty(text)) {
				return "Element with text: "+truncate(text, 50);
			}
			else if(isNotEmpty(className)) {
				return "Element with class: "+className;
			}
			else if(isNotEmpty(placeHolder)) {
				return "Element with placeHolder: "+placeHolder;
			}
		} catch (Exception e) {
			logger.error("Unable to describe the element: "+e.getMessage());
		}
		return "Unable to describe the element";
			 
		
	}
	
	
	// utility method to check if string is not null or empty
	private boolean isNotEmpty(String value) {
		return value!=null && !value.isEmpty();
	}
	
	//utility method truncate long string
	private String truncate(String value, int maxLen) {
		if(value==null || value.length()<=maxLen) {
			return value;
		}
		
		return value.substring(0, maxLen)+"...";
	}
	
	
	
	//Utility method to border element
	public void applyBorder(By by, String color) {
		try {
			WebElement element = driver.findElement(by); // -> locate the element
			
			//Apply the border
			String script = "arguments[0].style.border='3px solid '"+color+"";
			
			JavascriptExecutor js = (JavascriptExecutor)driver;
			js.executeScript(script, element);
			
			logger.info("Applied the border with color "+color+" to the element "+getElementDescription(by));
		} catch (Exception e) {
			logger.warn("Failed to apply color to an element: "+getElementDescription(by), e);
		}
		
		
	}
}
