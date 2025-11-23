package OrangeHRM.Test;

import org.testng.SkipException;
import org.testng.annotations.Test;

import Base.BaseClass;
import Utilities.ExtentManager;

public class DummyClass extends BaseClass {

	@Test
	public void DummyTest() {
		
	//	ExtentManager.startTest("DUMMY 1 TEST"); -> This jhas been implementd in TestListener class

		String title = getDriver().getTitle();
		
		ExtentManager.logStep("Verifying the title");
		assert title.equals("OrangeHRM"):"Test passed - Title is correct";
		
		System.out.println("Test Passed!");
		
		ExtentManager.logASkip("This test case is skipped");
		throw new SkipException("Skipping the test as part of testing");
	}
}
