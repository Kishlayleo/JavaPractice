package Programs;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Program2 {

	public static void main(String[] args) throws InterruptedException {
			
		
		System.setProperty("webdriver.edge.driver", "D:\\SeleniumWorkspace\\UAT\\UAT\\Drivers\\msedgedriver.exe");

		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://empowertrackerdev.thinkhts.com:4000/login");
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.findElement(By.id("email")).sendKeys("super_admin@healthtechsolutions.com");

		driver.findElement(By.id("password")).sendKeys("pass@1234");

		driver.findElement(By.xpath("//button[text()='Login']")).click();
		
		driver.findElement(By.linkText("Report Definitions")).click();
		
		//Finding webelement "Report B" and disable it.
		driver.findElement(By.xpath("//td[text()='Report B']/..//a[@class='delete-document']")).click();
		driver.findElement(By.xpath("//button[text()='Yes, Disable it!']")).click();
		
		//Capturing disable popup message and performing validation
		String disablemessage = driver.findElement(By.xpath("//h2[text()='Document was disabled successfully !!']")).getText();
		System.out.println(disablemessage);
		SoftAssert asrt = new SoftAssert();
		asrt.assertEquals(disablemessage, "Document was disabled successfully !!", "diabled successfully");
		asrt.assertAll();
		
		//Finding webelement "Repor B" and enable it.
		driver.findElement(By.xpath("//p[text()='InActive']")).click();
		driver.findElement(By.xpath("//td[text()='Report B']/..//a[@class='enable-document']")).click();
		driver.findElement(By.xpath("//button[text()='Yes, Enable it!']")).click();
		
		//capturing enable popup message and performing validation
		String enablemessage = driver.findElement(By.xpath("//h2[text()='Document was enabled successfully !!']")).getText();
		System.out.println(enablemessage);
		SoftAssert asrt1 = new SoftAssert();
		asrt1.assertEquals(enablemessage, "Document was enabled successfully !!", "enabled successfully");
		asrt1.assertAll();
		
		
		driver.quit();
		}

}
