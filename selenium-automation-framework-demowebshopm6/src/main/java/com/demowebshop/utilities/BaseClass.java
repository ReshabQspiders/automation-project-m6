package com.demowebshop.utilities;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

public class BaseClass {
	public static WebDriver driver;
	public  FileUtility fu;
	public  WebDriverUtility wdu;
	public  String browserName;
	public  String url;
	public  String validEmail;
	public  String validPassword;
	@BeforeSuite(alwaysRun = true)
	public void cofigBeforeSuite() {
		System.out.println("Initilizing Suite execution");
	}
	@BeforeTest(alwaysRun = true)
	public void cofigBeforeTest() {
		System.out.println("Initilizing test execution");
	}
	@BeforeClass(alwaysRun = true)
	public void cofigBeforeClass() throws FileNotFoundException, IOException {
		System.out.println("Initilizing test class execution");
		//Read common data
		fu=new FileUtility();
		browserName = fu.readKeyValue(FrameworkConstants.propertiesFilePath,"browser");
		url = fu.readKeyValue(FrameworkConstants.propertiesFilePath,"applicationUrl");
		validEmail = fu.readKeyValue(FrameworkConstants.propertiesFilePath,"email");
		validPassword = fu.readKeyValue(FrameworkConstants.propertiesFilePath,"password");
	}
	//@Parameters("browserName")
	@BeforeMethod(alwaysRun = true)
	public void cofigBeforeMethod() {
		System.out.println("Initilizing test method execution");
		//Launching browser
		if (browserName.contains("chrome")) {
			driver=new ChromeDriver();
		} else if (browserName.contains("edge")) {
			driver=new EdgeDriver();
		}else if (browserName.contains("firefox")) {
			driver=new FirefoxDriver();
		}
		wdu=new WebDriverUtility(driver);
		WaitUtility wu=new WaitUtility(driver);
		//maximize
		wdu.maximizeTheBrowser();
		//implicitwait
		wu.globalWait(15);
		//navigate to application 
		wdu.openApplication(url);
	}
	@AfterMethod(alwaysRun = true)
	public void cofigAfterMethod() {
		System.out.println("Terminating test method execution");
		//Quit browser
		wdu.quitBrowser();
	}
	@AfterClass(alwaysRun = true)
	public void cofigAfterClass() {
		System.out.println("Terminating test class execution");
	}
	@AfterTest(alwaysRun = true)
	public void cofigAfterTest() {
		System.out.println("Terminating test execution");
	}
	@AfterSuite(alwaysRun = true)
	public void configAfterSuite() {
		System.out.println("Terminating suite execution");
	}


}
