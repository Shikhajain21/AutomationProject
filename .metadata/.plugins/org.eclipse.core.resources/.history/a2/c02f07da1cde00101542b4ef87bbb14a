
package com.Ecommerce.GenericLib;

import java.io.File;
import java.io.IOException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class CustomeListener implements ITestListener {
	@Override
	public void onTestFailure(ITestResult result) {
		
		
		String name = result.getMethod().getMethodName();
		String date = WebDriverUtility.getCurrentDateTime();
		String newName = name+date;
		
		TakesScreenshot t = (TakesScreenshot) BaseTest.driver;
		File src = t.getScreenshotAs(OutputType.FILE);
		File dest = new File("./src/test/resources/FailedScreenshot/" +newName+".png");
		try {
			FileHandler.copy(src, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Screenshot taken sucessfully");

	}
}
