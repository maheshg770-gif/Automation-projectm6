package com.demowebshop.login;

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

import com.demowebshop.object_repository.LoginPage;
import com.demowebshop.object_repository.WelcomePage;
import com.demowebshop.utilities.BaseClass;

import com.demowebshop.utilities.JavaUtility;
import com.demowebshop.utilities.ListenerImplementation;
@Listeners(ListenerImplementation.class)
public class LoginTest extends BaseClass
{
	@Test(groups = {"Smoke"})
	public void loginAsValidUser() throws FileNotFoundException, IOException
	{
		// Read the data from the properties file
	    JavaUtility ju = new JavaUtility();
	    WelcomePage wp =new WelcomePage(driver);
	    LoginPage lp = new LoginPage(driver);
		// click on login link
		wp.clickOnLoginLink();
		// Login as user
		lp.loginAsValidUser(validEmail, validPassword);
		// Verify user is logged-in
		Assert.assertTrue(wp.getValidUserEmailProfileLink().isDisplayed());
         
		 //TakesScreenshot ts = (TakesScreenshot) driver;
		// File src = ts.getScreenshotAs(OutputType.FILE);
		 //File trg = new File("./failure_screenshots/ss"+ju.getTimeStamp()+".png");
		 //FileHandler.copy(src, trg);
         
	}
}

