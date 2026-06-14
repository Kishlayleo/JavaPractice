package com.mcotracker.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.mcotracker.qa.genric.CaptureSystemTime;
import com.mcotracker.qa.genric.TestBaseAll;

public class Tracker_Criteriapage extends TestBaseAll{

	public Tracker_Criteriapage(WebDriver driver) 
	{
		super(driver);
	}
	
	@FindBy(xpath="//button[text()='Send Reminder']")
	public WebElement reminderbtn;
	
	public void reminderClick()
	{
		reminderbtn.click();
	}
	public void mcoNotified()
	{
		String message = driver.findElement(By.xpath("//h2[text()='MCO has been notified.']")).getText();
		System.out.println(message);
	}
	//static String systemtime;
	public String emailReminderTime()
	{
		String systemtime = CaptureSystemTime.systemTime();
		//System.out.println("Email Reminder Time   " + systemtime);
		return systemtime;
	} 

}
