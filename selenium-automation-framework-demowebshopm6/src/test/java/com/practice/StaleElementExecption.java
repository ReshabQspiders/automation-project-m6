package com.practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

public class StaleElementExecption {
	@FindBys({@FindBy(id = ""),@FindBy(name = "")})
	WebElement ele;

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.google.com/");
		Thread.sleep(2000);
		//loacte the search text field
		WebElement searchTextField = driver.findElement(By.id("ti6dpd"));
		searchTextField.sendKeys("apple");
		Thread.sleep(2000);
		driver.navigate().refresh();
		searchTextField.sendKeys("apple");
		

	}

}
