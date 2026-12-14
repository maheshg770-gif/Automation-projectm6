package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage 
{
	WebDriver driver;
	public RegisterPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);	
	}
	@FindBy(id="gender-male")
	private WebElement maleRadioButton;
	@FindBy(id="gender-female")
	private WebElement femaleRadioButton;
	@FindBy(id="FirstName")
	private WebElement firstNameTextField;
	@FindBy(id="LastName")
	private WebElement LastNameTextField;
	@FindBy(id="Email")
	private WebElement emailTextField;
	@FindBy(id="Password")
	private WebElement passwordTextField;
	@FindBy(id="ConfirmPassword")
	private WebElement confirmPasswordTextField;
	@FindBy(id="register-button")
	private WebElement registerButton;
	//getters
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getMaleRadioButton() {
		return maleRadioButton;
	}
	public WebElement getFemaleRadioButton() {
		return femaleRadioButton;
	}
	public WebElement getFirstNameTextField() {
		return firstNameTextField;
	}
	public WebElement getLastNameTextField() {
		return LastNameTextField;
	}
	public WebElement getEmailTextField() {
		return emailTextField;
	}
	public WebElement getPasswordTextField() {
		return passwordTextField;
	}
	public WebElement getConfirmPasswordTextField() {
		return confirmPasswordTextField;
	}
	// Business Logic
	public void registerAsNewUser(String gender, String firstName, String lastName
			, String emailA,int randomNum, String emailB, String password)
	{
		if (gender.contains("male"))
		{
			maleRadioButton.click();
		}
		else 
		{
			femaleRadioButton.click();
		}
		firstNameTextField.sendKeys(firstName);
		LastNameTextField.sendKeys(lastName);
		emailTextField.sendKeys(emailA+randomNum+emailB);
		passwordTextField.sendKeys(password);
		confirmPasswordTextField.sendKeys(password);
		registerButton.click();
	}
}

