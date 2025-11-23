package Base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import ActionDriver.ActionDriver;
import Utilities.ExtentManager;
import Utilities.LoggerManager;

public class BaseClass {

	protected static Properties prop;
	//protected static WebDriver driver;
	//private static ActionDriver actionDriver;
	
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	private static ThreadLocal<ActionDriver> actionDriver = new ThreadLocal<>();
	public static final Logger logger = LoggerManager.getLogger(BaseClass.class);
	
	

	@BeforeSuite
	public void loadConfig() throws IOException {
		// Load the config file
		prop = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
		prop.load(fis);
		
		logger.info("Config.properties file is loaded");
		
		//ExtentManager.getReporter();  --> This has been implemented in ITestListner
	}
	
	@BeforeMethod
	public synchronized void setup() throws IOException {
		System.out.println("Setting up the WebDriver");
		launchBrowser();
		configureBrowser();
		staticWait(9);
		
		logger.info("WebDriver is initialized and Browser is maximized");
		logger.trace("This is trace message");
		logger.error("This is error message");
		logger.debug("This is debug message");
		logger.fatal("This is fatal message");
		logger.warn("This is warn message");
	
		// initialize the actionDriver object once only
		/*if(actionDriver == null) {
			actionDriver = new ActionDriver(driver);
			logger.info("Action Driver instance is created");
		}
		*/
		
		//Initialize actionDriver for the current thread
		actionDriver.set(new ActionDriver(getDriver()));
		logger.info("ActionDriver initialize for thread: "+Thread.currentThread().getId());
	}
	

	private synchronized void launchBrowser() {

		// Initialize the WebDriver based on browser defined in config.properties file
		String browser = prop.getProperty("browser");

		if (browser.equalsIgnoreCase("chrome")) {
//			driver = new ChromeDriver();
		
			driver.set(new ChromeDriver());
			ExtentManager.registerDriver(getDriver());
			logger.info("Chrome Driver instance is created");
			
		} else if (browser.equalsIgnoreCase("firefox")) {
//			driver = new FirefoxDriver();
			
			ExtentManager.registerDriver(getDriver());
			
			driver.set(new FirefoxDriver());
			logger.info("Firefox Driver instance is created");
			
		} else if (browser.equalsIgnoreCase("edge")) {
//			driver = new EdgeDriver();
			
			ExtentManager.registerDriver(getDriver());
			
			driver.set(new EdgeDriver());
			logger.info("Edge Driver instance is created");

		} else {
			throw new IllegalArgumentException("Browser Not Supported " + browser);
		}
	}

	private void configureBrowser() {
		// Implicit Wait
		int wait = Integer.parseInt(prop.getProperty("implicitWait"));
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(wait));

		// Maximize the driver
		getDriver().manage().window().maximize();

		// Navigate to url
		try {
			getDriver().get(prop.getProperty("url"));
		} catch (Exception e) {
			System.out.println("Failed to Navigate to the url: "+e.getMessage());
		}
	}


	@AfterMethod
	public synchronized  void tearDown() {
		try {
			if (getDriver() != null) {
				getDriver().quit();
			}
		} catch (Exception e) {
			logger.info("Unable to quit the browser "+e.getMessage());
		}
		
		driver.remove();
		actionDriver.remove();

		//driver = null;
		//actionDriver = null;
	
	//	ExtentManager.endTest(); ->This jhas been implementd in TestListener class

	}
	
	public void staticWait(int seconds) {
		LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
	}
	
	//Driver getter method
//		public WebDriver getDriver() {
//			return driver;
//		}
	
	
//  getter method for WebDriver
	public static WebDriver getDriver() {
		if(driver.get()==null) {
			throw new IllegalStateException("WebDriver is not initialize");
		}
		return driver.get();
	}
	
	
//  getter method for ActionDriver
	public static ActionDriver getActionDriver() {
		if(actionDriver.get()==null) {
			throw new IllegalStateException("ActionDriver is not initialize");
		}
		return actionDriver.get();
	}
//		
//	//Driver setter method
//		public WebDriver setDriver(WebDriver driver) {
//			return this.driver = driver;
//		}
		
	// get prop variable
		public static Properties getProp() {
			return prop;
		}
		
}
