package cbfx.web.Utils;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import OrangeH.Test.BaseClass;


public class Reports implements ITestListener {
	
	
	public void onTestSuccess(ITestResult result) {
	    System.out.println(result.getTestName());
	    try {
	    	Object testClass = result.getInstance();
            WebDriver driver = ((BaseClass) testClass).driver;
			ScreenShot.getScreenshot(driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	  }

	  /**
	   * Invoked each time a test fails.
	   *
	   * @param result <code>ITestResult</code> containing information about the run test
	   * @see ITestResult#FAILURE
	   */
	  public void onTestFailure(ITestResult result) {
		  try {
				Object testClass = result.getInstance();
	            WebDriver driver = ((BaseClass) testClass).driver;
				ScreenShot.getScreenshot(driver);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		 
	    // not implemented
	  }
	  public void onFinish(ITestContext context) {
		  
		  }


}
