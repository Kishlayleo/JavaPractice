package com.orangehrm.qa.generic;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestBase implements AutoConstant{
	
	public WebDriver driver;

	@BeforeMethod
	public void initilization()
	{
		String browser = Excel.getData("Navigate", 1, 0);
		
		if(browser.equals("chrome"))
		{
			System.setProperty(chrome_key, chrome_value);
//			driver = new ChromeDriver();
		}
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(Excel.getData("Navigate", 1, 1));
	}
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}

}
