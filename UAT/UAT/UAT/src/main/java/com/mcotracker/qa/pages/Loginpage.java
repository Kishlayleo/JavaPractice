package com.mcotracker.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.mcotracker.qa.genric.TestBaseAll;

public class Loginpage extends TestBaseAll{
	
	
	public Loginpage(WebDriver driver)
	{
		super(driver);
	}
	
	
	By un = By.id("email");
	By pa = By.id("password");
	By click = By.xpath("//button[text()='Login']");
	
	public void username(String email)
	{
		driver.findElement(un).sendKeys(email);
	}
	public void password(String pass)
	{ 
		driver.findElement(pa).sendKeys(pass);
	}
	public void loginbutton()
	{
		driver.findElement(click).click();
	}

}
