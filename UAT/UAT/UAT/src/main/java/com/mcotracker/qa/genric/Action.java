package com.mcotracker.qa.genric;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class Action 
{
	public static void moveToElement(WebDriver driver,WebElement ele)
	{
		Actions act = new Actions(driver);
		act.moveToElement(ele).build().perform();
	}
	
	public static void moveToElementAndClick(WebDriver driver,WebElement ele)
	{
		Actions act = new Actions(driver);
		act.click(ele).build().perform();
	}
	
	public static void moveToElementAndEntervalue(WebDriver driver,WebElement ele,String value)
	{
		Actions act = new Actions(driver);
		act.sendKeys(ele, value).build().perform();
	}
	

}
