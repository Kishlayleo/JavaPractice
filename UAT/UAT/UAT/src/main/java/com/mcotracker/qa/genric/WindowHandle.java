package com.mcotracker.qa.genric;

import java.util.Iterator;

import org.openqa.selenium.WebDriver;

public class WindowHandle 
{
	public static void switchToChildWindow(WebDriver driver)
	{
		Iterator<String> wh = driver.getWindowHandles().iterator();
		while(wh.hasNext())
		{
			driver.switchTo().window(wh.next());
		}
	}
	
	public static void switchToParentWindow(WebDriver driver)
	{
		Iterator<String> wh = driver.getWindowHandles().iterator();
		String parent = wh.next();
		driver.switchTo().window(parent);
	}
}
