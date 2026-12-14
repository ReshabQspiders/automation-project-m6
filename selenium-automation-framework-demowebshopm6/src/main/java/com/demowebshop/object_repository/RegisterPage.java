package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.demowebshop.utilities.JavaUtility;

public class RegisterPage {
	WebDriver driver;
	public RegisterPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="gender-male")
	private WebElement maleRadioButton;
	@FindBy(id="gender-female")
	private WebElement femaleRadioButton;
	@FindBy(id="FirstName")
	private WebElement firstNameTextfield;
	@FindBy(id="LastName")
	private WebElement lastNameTextfield;
	@FindBy(id="Email")
	private WebElement emailTextfield;
	@FindBy(id="Password")
	private WebElement passwordTextfield;
	@FindBy(id="ConfirmPassword")
	private WebElement confirmPasswordTextfield;
	@FindBy(id="register-button")
	private WebElement registerButton;
	//getters
	public WebElement getMaleRadioButton() {
		return maleRadioButton;
	}
	public WebElement getFemaleRadioButton() {
		return femaleRadioButton;
	}
	public WebElement getFirstNameTextfield() {
		return firstNameTextfield;
	}
	public WebElement getLastNameTextfield() {
		return lastNameTextfield;
	}
	public WebElement getEmailTextfield() {
		return emailTextfield;
	}
	public WebElement getPasswordTextfield() {
		return passwordTextfield;
	}
	public WebElement getConfirmPasswordTextfield() {
		return confirmPasswordTextfield;
	}
	public WebElement getRegisterButton() {
		return registerButton;
	}
	//Business login
	public void registerAsNewUser(String gender,String firstName,String lastName
			,String emailA,int randomNum,String emailB,String password) {
		if (gender.contains("male")) {
			maleRadioButton.click();
		} else {
			femaleRadioButton.click();
		}
		firstNameTextfield.sendKeys(firstName);
		lastNameTextfield.sendKeys(lastName);
		emailTextfield.sendKeys(emailA+randomNum+emailB);
		passwordTextfield.sendKeys(password);
		confirmPasswordTextfield.sendKeys(password);
		registerButton.click();
	}
	
}
