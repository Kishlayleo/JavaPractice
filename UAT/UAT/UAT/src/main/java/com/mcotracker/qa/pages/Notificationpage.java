package com.mcotracker.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.mcotracker.qa.genric.TestBaseAll;

public class Notificationpage extends TestBaseAll{

	public Notificationpage(WebDriver driver) 
	{
		super(driver);
	}
	public void viewNotification(String report, String month, String year)
	{
		driver.findElement(By.xpath("//b[text()=' "+report+" , "+month+"- "+year+"']/../..//a[text()=' View details ']")).click();
	}

}
