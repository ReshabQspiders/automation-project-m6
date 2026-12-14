package com.demowebshop.register;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.demowebshop.object_repository.RegisterPage;
import com.demowebshop.object_repository.RegisterResultPage;
import com.demowebshop.object_repository.WelcomePage;
import com.demowebshop.utilities.BaseClass;
import com.demowebshop.utilities.DataProviderImplementation;
import com.demowebshop.utilities.ExcelUtility;
import com.demowebshop.utilities.JavaUtility;
import com.demowebshop.utilities.ListenerImplementation;

@Listeners(ListenerImplementation.class)
public class RegisterTest extends BaseClass {
	@Test(groups = {"Smoke","Regression"})
	public void registerAsNewUser()throws FileNotFoundException, IOException {
		JavaUtility ju = new JavaUtility();
		// Read the data from excel file
		ExcelUtility eu = new ExcelUtility();
		String gender = eu.readCellData("UserRegistration", 1, 0);
		String firstName = eu.readCellData("UserRegistration", 1, 1);
		String lastName = eu.readCellData("UserRegistration", 1, 2);
		String emailA = eu.readCellData("UserRegistration", 1, 3);
		String emailB = eu.readCellData("UserRegistration", 1, 4);
		String password = eu.readCellData("UserRegistration", 1, 5);
		WelcomePage wp = new WelcomePage(driver);
		RegisterPage rp = new RegisterPage(driver);
		RegisterResultPage rrp = new RegisterResultPage(driver);	
		// Click in Register Link
		wp.clickOnRegisterLink();
		// Enter registration Details
		rp.registerAsNewUser(gender, firstName, lastName, emailA,ju.getRandomNo(), 
				emailB, password);
		// Verify user is registered
		Assert.assertTrue(rrp.getRegistationSuccessMessage().isDisplayed());
	}
	
	@Test(dataProvider = "RegistrationData",
			dataProviderClass = DataProviderImplementation.class)
	public void registerMultipleNewUser(String gender,String firstName,
			String lastName,String emailA,String emailB,String password) {
		JavaUtility ju = new JavaUtility();
		WelcomePage wp = new WelcomePage(driver);
		RegisterPage rp = new RegisterPage(driver);
		RegisterResultPage rrp = new RegisterResultPage(driver);	
		wp.clickOnRegisterLink();
		rp.registerAsNewUser(gender, firstName, lastName, emailA,ju.getRandomNo(), 
				emailB, password);
		Assert.assertTrue(rrp.getRegistationSuccessMessage().isDisplayed());
	}

}
