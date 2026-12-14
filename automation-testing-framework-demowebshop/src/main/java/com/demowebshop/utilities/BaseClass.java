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

public class BaseClass 
{
	public static WebDriver driver;
	public WebDriverUtility wu;
	public String browserName;
	public String url;
	public String validEmail;
	public String validPassword;
		@BeforeSuite
		public void configBeforeSuite()
		{
			System.out.println("Initializing Suit Execution");
		}
		@BeforeTest
		public void configBeforeTest()
		{
			System.out.println("Initializing Test Execution");
		}
		@BeforeClass(alwaysRun = true)
		public void configBeforeClass() throws FileNotFoundException, IOException
		{
			System.out.println("Initializing Test Class Execution");
			FileUtility fu= new FileUtility();
		    browserName = fu.readKeyValue(FrameworkConstants.propertyFilePath,"Browser");
			url = fu.readKeyValue(FrameworkConstants.propertyFilePath,"ApplicationUrl");
			validEmail =fu.readKeyValue(FrameworkConstants.propertyFilePath,"Email");
			validPassword = fu.readKeyValue(FrameworkConstants.propertyFilePath,"Password");
		}
		@BeforeMethod(alwaysRun = true)
		public void configBeforeMethod()
		{
			System.out.println("Initialize Test Method Execution");
			// Launching the browser
			if (browserName.contains("chrome")) 
			{
				driver=new ChromeDriver();
			} else if(browserName.contains("edge"))
			{
				driver = new EdgeDriver();
			}
			else if(browserName.contains("firefox"))
			{
				driver = new FirefoxDriver();
			}
			wu = new WebDriverUtility(driver);
			WaitUtility wtu = new WaitUtility(driver);
			// maximize
			wu.maximizeTheBrowser();
			// Implicit wait
			wtu.globalWait(10);
			// Navigate to application
			wu.openApplication(url);
		}
		@AfterMethod(alwaysRun = true)
		public void configAfterMethod()
		{
			System.out.println("Terminating Test Method Execution");
			// Quit the browser
			wu.quitBrowser();
		}
		@AfterClass
		public void configAfterClass()
		{
			System.out.println("Terminating Test Class Execution");
		}
		@AfterTest
		public void configAfterTest()
		{
			System.out.println("Terminating Test Execution");
		}
		@AfterSuite
		public void configAfterSuit()
		{
			System.out.println("Terminating Suit Execution");
		}
	}


