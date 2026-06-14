package Programs;

import java.text.SimpleDateFormat;
import java.text.DateFormat;
import java.util.Date;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class captureTime {

	

	public static void main(String[] args) throws InterruptedException {
		
		String report = "AB-09_Criteria Failure Test Report";
		String month = "Apr";
		String year = "2024";
		
		System.setProperty("webdriver.edge.driver", "D:\\SeleniumWorkspace\\UAT\\UAT\\Drivers\\msedgedriver.exe");
		
		WebDriver driver = new EdgeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://empowertrackerdev.thinkhts.com:4000/login");
		
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		
		//LOGIN INTO THE APPLICATION AND NAVIGATE TO TRACKER SECTION.
		driver.findElement(By.id("email")).sendKeys("super_admin@healthtechsolutions.com");
		driver.findElement(By.id("password")).sendKeys("pass@1234");
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		driver.findElement(By.xpath("//a[text()='Tracker']")).click();
		
		
		driver.findElement(By.xpath("//td[text()='"+report+"']/..//a[@data-month='"+month+"']")).click();
		driver.findElement(By.xpath("//button[text()='Send Reminder']")).click();
		
		String message = driver.findElement(By.xpath("//h2[text()='MCO has been notified.']")).getText();
		System.out.println(message);
		
		DateFormat formatedate = new SimpleDateFormat("MMM dd, yyyy hh:mm a");
		Date systemDate = new Date();
		System.out.println(systemDate);
		formatedate.setTimeZone(TimeZone .getTimeZone("America/New_York"));
		String date = formatedate.format(systemDate);
		System.out.println(date);
		
		
		
		/*LocalDateTime time = LocalDateTime.now();
		ZonedDateTime timeUTC = time.atZone(ZoneId.of("UTC"));
		ZonedDateTime kentuckytimeUTC = timeUTC.withZoneSameInstant(ZoneId.of("America/New_York"));
		String correctformat = kentuckytimeUTC.format(DateTimeFormatter.ofPattern("MMM dd, yyyy hh:mm a"));*/
		
		try
		{
			Thread.sleep(2000);
			driver.findElement(By.xpath("//i[text()='apps']")).click();

		}
		catch (ElementClickInterceptedException t1)
		{
			//System.out.println(t1);
			JavascriptExecutor js = (JavascriptExecutor)driver;
			js.executeScript("argument[0].click();", driver.findElement(By.xpath("//i[text()='apps']")));
		}
		
		driver.findElement(By.xpath("//div[text()='Notifications']")).click();
		driver.findElement(By.xpath("//b[text()=' "+report+" , "+month+"- "+year+"']/../..//a[text()=' View details ']")).click();
		String emailtime = driver.findElement(By.xpath("//b[text()='Email Sent At']/../../..//div[2]/h4")).getText();
		System.out.println(emailtime);
		
		if(emailtime.equals(date)) //b[text()='Email Sent At']/../../..//h4[text()='Jul 04, 2024 11:21 PM']
		{
			System.out.println("reminder sent on the right time");
		}
		else
		{
			System.out.println("reminder not sent at the right time");
		}
		
		driver.quit();
		
	}

}
