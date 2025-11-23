package Listeners;

import java.lang.reflect.Constructor;

import org.testng.IAnnotationTransformer;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.ITestAnnotation;

import com.sun.jdi.Method;

import Base.BaseClass;
import Utilities.ExtentManager;
import Utilities.RetryAnalyzer;

public class TestListeners implements ITestListener, IAnnotationTransformer{

	//@Override
	public void transform(ITestAnnotation annotation, Class testClass, Constructor constructor, Method testMethod) {
		annotation.setRetryAnalyzer(RetryAnalyzer.class);
	}
	
	//Triggered when test starts
	@Override
	public void onTestStart(ITestResult result) {
		String testName = result.getMethod().getMethodName();
//		Start loggin in extent report
		ExtentManager.startTest(testName);
		ExtentManager.logStep("Test Started: "+testName);
	}

	//Triggered when test succeeds
	@Override
	public void onTestSuccess(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		ExtentManager.logStepWithScreenshot(BaseClass.getDriver(), "Test Case Passed Successfully!", "Test end: "+testName+" Test Passed");
		
		if(!result.getTestClass().getName().toLowerCase().contains("api")) {
			ExtentManager.logStepWithScreenshot(BaseClass.getDriver(), "Test Passed Successfully!", "Test End: "+testName+"- Test passed");
		}
		else {
			ExtentManager.logStepValidationForAPI("Test End: "+testName+"- Test Passed");

		}
	
	}

	//Triggered when test fails
	@Override
	public void onTestFailure(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		String faliureMsg=result.getThrowable().getMessage();
		ExtentManager.logStep(faliureMsg);
	
		if(!result.getTestClass().getName().toLowerCase().contains("api")) {
			ExtentManager.logFailure(BaseClass.getDriver(), "Test Failed", "Test End: "+testName+" Test Failed");
		}
		else {
			ExtentManager.logFailureAPI("Test End: "+testName+" Test Failed");

		}
	}

	
	//Trigered when test skips
	@Override
	public void onTestSkipped(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		ExtentManager.logASkip("Test Skipped : "+testName);
	}

	//Triggered when suite start
	@Override
	public void onStart(ITestContext context) {
		//Initialize the extent report
		ExtentManager.getReporter();
	}
	
	
	//Triggered when suite ends
	@Override
	public void onFinish(ITestContext context) {
		//Flush the extent report
		ExtentManager.endTest();
	}
}
