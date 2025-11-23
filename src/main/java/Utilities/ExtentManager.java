package Utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

	private static ExtentReports extent;
	private static ThreadLocal<ExtentTest> test= new ThreadLocal<>();
	
	private static Map<Long, WebDriver> driverMap = new HashMap<>();
	
	
	//Initialize the extent report
	public synchronized static ExtentReports getReporter() {
		if(extent==null) {
			String reportPath = System.getProperty("user.dir")+"/src/test/resources/ExtentReports/ExtentReports/html";
			
			ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
			spark.config().setReportName("Automation Test Report");
			spark.config().setDocumentTitle("OrangeHRM Report");
			spark.config().setTheme(Theme.DARK);
			
			extent = new ExtentReports();
			extent.attachReporter(spark);
			
			//Adding system information
			extent.setSystemInfo("Operation System", System.getProperty("os.name"));
			extent.setSystemInfo("Java Version", System.getProperty("java.version"));
			extent.setSystemInfo("User Name", System.getProperty("user.name"));
			

		}
		
		return extent;
	}
	
	
	//Start the test
	public synchronized static ExtentTest startTest(String testName) {
		
		ExtentTest extentTest = getReporter().createTest(testName);
		test.set(extentTest);
		
		return extentTest;
	}
	
	
	//end a test
	public synchronized static void endTest() {
		getReporter().flush();
	}
		
	
	// get current Thread's test
	public  synchronized static ExtentTest getTest() {
		return test.get();
	}
	
	
	// method to get the name the current Thread
	
	public static String getTestName() {
		ExtentTest  currentTest = getTest();
		
		if(currentTest!=null) {
			return currentTest.getModel().getName();
		}
		else {
			return "No test is active for this thread";
		}
	}
	
	
	// log a step
	public static void logStep(String logMessage) {
		getTest().info(logMessage);
	}
	
	
	// LOG A Step validation with screenshot
	public static void logStepWithScreenshot(WebDriver driver, String logMessage, String screenshotMessage) {
		getTest().pass(logMessage);
		
		//SCREENSHOT method
		try {
			attachScreenshot(driver, screenshotMessage);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	// LOG A Step validation for API
		public static void logStepValidationForAPI( String logMessage) {
			getTest().pass(logMessage);
			
		}
	
	
	// log a faliure 
	public static void logFailureAPI(String logMessage) {
		getTest().fail(logMessage);	
		
	}
	
	// log a faliure for API
	public static void logFailure(WebDriver driver, String logMessage, String screenshotMessage) {
		getTest().fail(logMessage);
		
		//SCREENSHOT method
		try {
			attachScreenshot(driver, screenshotMessage);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	
	// log a skip
	public static void logASkip(String logMessage) {
		getTest().skip(logMessage);
	}
	
	
	// take a screenshot with date and time in the file
	public static String takeScreenshott(WebDriver driver, String screenshotName)  {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		
		//Formate date and time in file name
		String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
		
		//saving ss to a file
		String destPath = System.getProperty("user.dir")+"/src/test/resources/screenshots/"+screenshotName+"_"+timestamp+".png";
		
		File finalPath = new File(destPath);
		try {
			FileUtils.copyFile(src, finalPath);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		//convert ss to base64 for embedding to report
		String base64format = convertToBase64Format(src);
		
		return base64format;
	}
	
	
	// Convert ss to base64Format
	public static String convertToBase64Format(File screenshotFile) {
		String base64Format = "";
		
		//read the file content into a byte array
		
		try {
			byte[] fileContent  = FileUtils.readFileToByteArray(screenshotFile);
			base64Format = Base64.getEncoder().encodeToString(fileContent);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		//convert the byte array to Base64 string
		return base64Format ;		
	}
	
	
	//Attach screenshot to report using base64
	public synchronized static void attachScreenshot(WebDriver driver, String message) {
		try {
			String screenshotBase64 = takeScreenshott(driver, getTestName());
			getTest().info(message, com.aventstack.extentreports.MediaEntityBuilder.createScreenCaptureFromBase64String(screenshotBase64).build());
		} catch (Exception e) {
			getTest().fail("Failed to attach screenshot "+message);
			e.printStackTrace();
		}
	}
	
	//register webdriver for current thread
	public static void registerDriver(WebDriver driver) {
		driverMap.put(Thread.currentThread().getId(), driver);
	}
}
