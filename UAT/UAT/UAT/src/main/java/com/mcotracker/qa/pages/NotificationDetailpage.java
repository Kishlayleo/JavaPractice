package com.mcotracker.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.mcotracker.qa.genric.TestBaseAll;

public class NotificationDetailpage extends TestBaseAll{

	public NotificationDetailpage(WebDriver driver) 
	{
		super(driver);
	}
	//String emailtime;
	public String captureEmailTime()
	{
		String emailtime = driver.findElement(By.xpath("//b[text()='Email Sent At']/../../..//div[2]/h4")).getText();
		//System.out.println("Email Received Notification Time   " + emailtime);
		return emailtime;
	}
	public void validateEmailTime(String systemtime, String emailtime)
	{
		if(emailtime.equals(systemtime)) 
		{
			System.out.println("reminder sent on the right time");
		}
		else
		{
			System.out.println("reminder not sent at the right time");
		}
	}

}
