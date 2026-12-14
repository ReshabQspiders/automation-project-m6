package com.practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class SampleBaseClass {
	public WebDriver driver;
	@Parameters("browser")
	@BeforeMethod
	public void cofigBeforeMethod(String browser) {
		System.out.println("Initilizing test method execution");
		if (browser.contains("chrome")) {
			driver=new ChromeDriver();
		} else if (browser.contains("edge")) {
			driver=new EdgeDriver();
		}
	}
	@AfterMethod
	public void cofigAfterMethod() {
		System.out.println("Terminating test method execution");
		driver.quit();
	}
	
}
