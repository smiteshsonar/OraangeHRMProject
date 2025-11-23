package Utilities;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer{

	private int retryCount = 0; // no of retries
	public static final int maxRetryCount = 2; // max number of restries
	
	@Override
	public boolean retry(ITestResult result) {
		if(retryCount<maxRetryCount) {
			retryCount++;
			return true; // Retry the test
		}
		
		return false;
	}

	
}
