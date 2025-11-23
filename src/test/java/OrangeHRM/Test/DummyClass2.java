package OrangeHRM.Test;

import org.testng.annotations.Test;

import Base.BaseClass;
import Utilities.ExtentManager;

public class DummyClass2 extends BaseClass {

	@Test
	public void DummyTest2() {
	//	ExtentManager.startTest("DUMMY 2 TEST"); -> This jhas been implementd in TestListener class

		String title = getDriver().getTitle();
		
		ExtentManager.logStep("Verifying the title");

		assert title.equals("OrangeHRM"):"Test Failed - Title is incorrect";
		
		ExtentManager.logStep("Validation successful");
		System.out.println("Test Passed!");
	}
}
