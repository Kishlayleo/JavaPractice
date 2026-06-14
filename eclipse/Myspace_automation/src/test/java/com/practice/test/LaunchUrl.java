package com.practice.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchUrl {

	public static void main(String[] args) {
		
		System.setProperty("Webdriver.chrome.driver", "D:\\projects\\automation\\Myspace_automation\\Drivers\\chromedriver-win64\\chromedriver-win64.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://populationmatters.org/lp-the-facts/?gad_source=1");
		
		String birthcount = driver.findElement(By.xpath("//p[@class='population-counter']")).getText();
		System.out.println(birthcount);
		
		driver.quit();

	}

}
