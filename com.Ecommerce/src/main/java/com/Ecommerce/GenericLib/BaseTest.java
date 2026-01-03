package com.Ecommerce.GenericLib;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;	
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseTest implements IAutoConstant {

	public FileUtility f = new FileUtility();
	public WebDriverUtility w = new WebDriverUtility();
	public ExcelUtility e = new ExcelUtility();
	public static WebDriver driver;

	@BeforeSuite
	public void connectingServer() {
		Reporter.log("server connected successfully✅", true);
	}

	@BeforeTest
	public void connectingDatabase() {
		Reporter.log("database connected successfully✅", true);
	}
	

	@Parameters("browser")
	@BeforeClass
	public void setUp(@Optional("chrome") String browser) {
		//String browser = f.readDataFromProperty(PROPPATH, BROWSER);
		Reporter.log("✅ " + browser + " launched sucessfully", true);
		String url = f.readDataFromProperty(PROPPATH, URL);
		switch (browser) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		default:
			Reporter.log("Invalid Browser❌");
		}
		w.maximizeWindow(driver);
		w.implicitWait(driver, TIMESECONDS);
		w.launch(driver, url);
	}

	@AfterClass
	public void tearDown() {
		driver.quit();
		Reporter.log("✅Browser closed sucessfully", true);
	}

	@AfterTest
	public void closingDatabase() {
		Reporter.log("database closed successfully✅", true);
	}

	@AfterSuite
	public void closingServer() {
		Reporter.log("server closed successfully✅", true);
	}
}