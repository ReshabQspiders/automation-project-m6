package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WelcomePage {
	WebDriver driver;
	public WelcomePage(WebDriver driver) {
		this.driver=driver;
		//Used to initilize the elements declared under PageFactory
		//annotations.
		PageFactory.initElements(driver, this);
	}
	@FindBy(linkText = "Log in")
	private WebElement loginLink;	
	@FindBy(linkText = "testqsp@gmail.com")
	private WebElement validUserEmailProfileLink;
	
	@FindBy(linkText = "Register")
	private WebElement registerLink;
	
	public WebElement getRegisterLink() {
		return registerLink;
	}
	public WebElement getValidUserEmailProfileLink() {
		return validUserEmailProfileLink;
	}	
	public WebElement getLoginLink() {
		return this.loginLink;
	}
	//Business Logic
	public void clickOnLoginLink() {
		loginLink.click();
	}
	public void clickOnRegisterLink() {
		registerLink.click();
	}

}
