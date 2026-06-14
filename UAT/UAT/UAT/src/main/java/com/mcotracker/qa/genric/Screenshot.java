package com.mcotracker.qa.genric;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.Reporter;

public class Screenshot implements Auto_Constant
{
	public static void getPhoto(WebDriver driver,String testName)
	{
		Date d = new Date();
		String d1 = d.toString();
		String date = d1.replace(":","-");
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dst = new File(photo_path+date+".png");
		try 
		{
			FileUtils.copyFile(src, dst);
		} 
		catch (IOException e) 
		{
			Reporter.log("Failed to take screenshot", true);
		}
		
	}

}
