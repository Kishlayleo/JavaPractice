package com.mcotracker.qa.genric;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

import org.openqa.selenium.WebDriver;

public class CaptureSystemTime extends TestBaseAll{

	public CaptureSystemTime(WebDriver driver) 
	{
		super(driver);
	}
	
	public static String systemTime()
	{
		DateFormat formatedate = new SimpleDateFormat("MMM dd, yyyy hh:mm a");
		Date systemDate = new Date();
		formatedate.setTimeZone(TimeZone .getTimeZone("America/New_York"));
		String date = formatedate.format(systemDate);
		return (date);
	}

}
