package com.mcotracker.qa.genric;


import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class DropDown 
{
	public static void selectByValue(WebElement ele,String value)
	{
		Select sc = new Select(ele);
		sc.selectByValue(value);
	}
	
	public static void selectByText(WebElement ele,String value)
	{
		Select sc = new Select(ele);
		sc.selectByVisibleText(value);
	}
	
	public static void selectByIndex(WebElement ele,int value)
	{
		Select sc = new Select(ele);
		sc.selectByIndex(value);
	}
	
	public static List<WebElement> getAllOption(WebElement ele)
	{
		Select sc = new Select(ele);
		return sc.getOptions();
	}
}
