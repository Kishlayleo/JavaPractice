package com.mcotracker.qa.genric;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class Scroll 
{
	public static void scrollDownToElement(WebDriver driver,WebElement ele)
	{
		Point p = ele.getLocation();
		int x = p.getX();
		int y = p.getY();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy("+x+","+y+")");
	}
	
	public static void scrollByValue(WebDriver driver,int xAxis,int yAxis)
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy("+xAxis+","+yAxis+")");
	}
	
	public static void scrollHorizontalToElement(WebDriver driver,WebElement ele)
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView()",ele);
	}
}
