package com.mcotracker.qa.genric;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;

public class WaitUntil 
{
	public static void verifyElement(WebDriver driver,WebElement ele)
	{
		WebDriverWait wait =  new WebDriverWait(driver, 10);
		try
		{
			wait.until(ExpectedConditions.visibilityOf(ele));
		}
		catch(NoSuchElementException e)
		{
			Reporter.log("Element not found",true);
			Assert.fail();
		}
	}
	
	public static void verifyTitle(WebDriver driver,String title)
	{
		WebDriverWait wait =  new WebDriverWait(driver, 10);
		try
		{
			wait.until(ExpectedConditions.titleContains(title));
			Reporter.log("Title Matching", true);
			
		}
		catch(Exception e)
		{
			Reporter.log("Title not Matching", true);
			Assert.fail();
		}
	}
	
	public static void waitForMilliSeconds(int milliseconds)
	{
		try 
		{
			Thread.sleep(milliseconds);
		} 
		catch (InterruptedException e) 
		{
			e.printStackTrace();
		}
	}
	
}
