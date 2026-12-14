package com.demowebshop.utilities;

import java.util.Set;

import org.openqa.selenium.WebDriver;

public class WebDriverUtility 
{
	WebDriver driver;
	public WebDriverUtility(WebDriver driver)
	{
	this.driver=driver;
	}
	// Maximize the browser
	public void maximizeTheBrowser()
	{
		driver.manage().window().maximize();
	}
	// Terminate the browser
	public void quitBrowser()
	{
		driver.quit();
	}
	// Fetch the title
	public String fetchTheTitle()
	{
		return driver.getTitle();
	}
	// Navigate to new application
	public void openApplication(String url)
	{
		driver.get(url);
	}
	public String fetchTheUrl()
	{
		return driver.getCurrentUrl();
	}
	// fetch window handle
	public String getWindowHandle()
	{
		return driver.getWindowHandle();
	}
	// fetch window handles
	public Set<String> getWindowHandles()
	{
		return driver.getWindowHandles();
	}
	// navigate to new application
	public void navigateTo(String url)
	{
		driver.navigate().to(url);
	}
	// refresh the page
	public void refresh()
	{
		driver.navigate().refresh();
	}
	// handle the new window
	public void switchToNewTab(String pageTitle)
	{
		for(String winId :driver.getWindowHandles())
		{
			driver.switchTo().window(winId);
			if(driver.getTitle().contains(pageTitle))
					{
						break;
					}
		}
		
		
	}
	
	
}
