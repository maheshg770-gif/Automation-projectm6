package com.demowebshop.register;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.demowebshop.object_repository.RegisterPage;
import com.demowebshop.object_repository.RegisterResultPage;
import com.demowebshop.object_repository.WelcomePage;
import com.demowebshop.utilities.BaseClass;
import com.demowebshop.utilities.ExcelUtility;

import com.demowebshop.utilities.JavaUtility;
import com.demowebshop.utilities.ListenerImplementation;
@Listeners(ListenerImplementation.class)
public class RegisterTest extends BaseClass
{
	@Test(groups = {"Regression","Smoke"
			
	})
	public void registerAsNewUser() throws FileNotFoundException, IOException
	{
		
		JavaUtility ju= new JavaUtility();
		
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
		wu.openApplication(url);
		driver.get(url);		
		// Click in Register link
		wp.clickOnRegisterLink();
		// Enter Registration Detail
		rp.registerAsNewUser(gender, firstName, lastName, emailA, ju.getRandomNo(), emailB, password);
		// Verify user is registered
		Assert.assertTrue(rrp.getRegistrationSuccessMessage().isDisplayed());
		
//		Reporter.log("Test Case: Pass", true);
//		if (rrp.getRegistrationSuccessMessage().isDisplayed())
//			System.out.println("Test Case: Pass");
//		else
//		{
//			System.out.println("Test Case: Fail");
//			TakesScreenshot ts = (TakesScreenshot) driver;
//			File src = ts.getScreenshotAs(OutputType.FILE);
//			File trg = new File("./failure_screenshots/ss"+ju.getTimeStamp()+".png");
//			FileHandler.copy(src, trg);
//		}

	}
}

