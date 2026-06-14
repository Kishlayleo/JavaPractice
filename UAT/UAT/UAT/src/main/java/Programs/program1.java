package Programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class program1 {

	public static void main(String[] args) throws InterruptedException {
		
	System.setProperty("webdriver.edge.driver", "D:\\SeleniumWorkspace\\UAT\\UAT\\Drivers\\msedgedriver.exe");	

	WebDriver driver = new EdgeDriver();
	driver.manage().window().maximize();
	driver.get("https://empowertrackerdev.thinkhts.com:4000/login");
	Thread.sleep(2000);
	
	driver.findElement(By.id("email")).sendKeys("super_admin@healthtechsolutions.com");
	Thread.sleep(1000);
	driver.findElement(By.id("password")).sendKeys("pass@1234");
	Thread.sleep(1000);
	driver.findElement(By.xpath("//button[text()='Login']")).click();
	Thread.sleep(2000);
	driver.findElement(By.id("apps-btn")).click();
	driver.findElement(By.xpath("//button[text()='Logout']")).click();
	Thread.sleep(2000);
	
	driver.quit();
	}

}
