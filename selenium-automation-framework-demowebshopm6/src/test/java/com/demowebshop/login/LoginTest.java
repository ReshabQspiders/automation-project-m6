package com.demowebshop.login;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.demowebshop.object_repository.LoginPage;
import com.demowebshop.object_repository.WelcomePage;
import com.demowebshop.utilities.BaseClass;
import com.demowebshop.utilities.JavaUtility;
import com.demowebshop.utilities.ListenerImplementation;

@Listeners(ListenerImplementation.class)
public class LoginTest extends BaseClass {
	@Test(groups = "Smoke")
	public void loginAsValidUser() throws FileNotFoundException, IOException{
		WelcomePage wp=new WelcomePage(driver);
		LoginPage lp=new LoginPage(driver);	
		// Click on Login Link
		wp.clickOnLoginLink();
		//Login as user
		lp.loginAsValidUser(validEmail, validPassword);			
		//Verify if the user is able to login successfully
		Assert.assertTrue(wp.getValidUserEmailProfileLink().isDisplayed());
	}
}
