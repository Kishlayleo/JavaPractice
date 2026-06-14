package com.mcotracker.qa.genric;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Base implements Auto_Constant{
	
	public WebDriver driver;
	
	@BeforeMethod
	public void beforeMethod()
	{
		String brow = Excel.getdata("Navigate", 1, 0);
		if(brow.equals("Edge"))
		{
		System.setProperty(edge_key, edge_value);	
		//WebDriverManager.edgedriver().setup();
		driver = new EdgeDriver();
		}
		else if(brow.equals("Chrome"))
		{
		System.setProperty(chrome_key, chrome_value);	
		//WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		driver.get(Excel.getdata("Navigate", 1, 1));
	}
	
	@AfterMethod
	public void afterMethod()
	{
		driver.quit();
	}

}
