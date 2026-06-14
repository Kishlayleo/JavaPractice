package com.mcotracker.qa.genric;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;


public abstract class TestBase 
{
	public WebDriver driver;
	
	
	public TestBase(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
}
