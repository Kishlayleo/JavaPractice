package com.orangehrm.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orangehrm.qa.generic.TestBase;
import com.orangehrm.qa.generic.TestBaseAll;

public class Loginpage extends TestBaseAll{

	
	public Loginpage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//input[@name='username']")
	public WebElement username;
	
	@FindBy(xpath="//input[@name='password']")
	public WebElement password;
	
	@FindBy(xpath="//button[@type='submit']")
	public WebElement click;
	
	public void username()
	{
		username.sendKeys("Admin");
	}
	public void password()
	{
		password.sendKeys("admin123");
	}
	public void loginbutton()
	{
		click.click();
	}

}
