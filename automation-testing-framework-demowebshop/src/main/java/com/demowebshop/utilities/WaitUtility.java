package com.demowebshop.utilities;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtility 
{
	WebDriver driver;
	public WaitUtility(WebDriver driver)
	{
		this.driver = driver;
	}
		// Implicit wait
	public void globalWait(long secondsToWait)
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(secondsToWait));
	}	
	// Element to be clickable
	public void waitTillElementIsClickable(long secondsTowait,WebElement target)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(secondsTowait));
		wait.until(ExpectedConditions.elementToBeClickable(target));
	}
	// Element to be visible
	public void waitTillElementIsVisible(long secondsTowait,WebElement target)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(secondsTowait));
		wait.until(ExpectedConditions.visibilityOf(target));
	}
	
}
