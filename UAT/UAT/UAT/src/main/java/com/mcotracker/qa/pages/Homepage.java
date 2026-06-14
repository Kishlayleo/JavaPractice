package com.mcotracker.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.mcotracker.qa.genric.TestBaseAll;

public class Homepage extends TestBaseAll{

	public Homepage(WebDriver driver) 
	{
		super(driver);	
	}
	
	@FindBy(xpath="//a[text()='Tracker']")
	public WebElement tracker;
	
	@FindBy(linkText="Report Definitions")
	public WebElement report;
	
	@FindBy(xpath="//i[text()='apps']")
	public WebElement appbutton;
	
	@FindBy(xpath="//div[text()='Notifications']")
	public WebElement notificationbtn;
	
	@FindBy(xpath="//button[text()='Logout']")
	public WebElement logoutbutton;
	
	@FindBy(xpath="//a[text()='Submission Library ']")
	public WebElement submissionlibrary;
	
	public void libraryClick()
	{
		submissionlibrary.click();
	}
	public void trackerClick()
	{
		tracker.click();
	}
	
	public void reportClick()
	{
		report.click();
	}
	public void appClick() throws InterruptedException
	{
		Thread.sleep(2000);
		appbutton.click();
	}
	public void notificationClick()
	{
		notificationbtn.click();
	}
	public void logoutClick()
	{
		logoutbutton.click();
	}
	
	
	

}
