package com.mcotracker.qa.genric;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Frame 
{
	public static void switchToFrame(WebDriver driver,WebElement ele)
	{
		driver.switchTo().frame(ele);
	}
	
	public static void switchToDefaultFrame(WebDriver driver)
	{
		driver.switchTo().defaultContent();
	}

}
