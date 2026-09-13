package com.orangehrm.qa.generic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class TestBaseAll {
	
public static WebDriver driver;
	
	public TestBaseAll(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}

}
