package Programs;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Example3 {

	public static void main(String[] args) {

		System.setProperty("webdriver.edge.driver", "D:\\SeleniumWorkspace\\UAT\\UAT\\Drivers\\msedgedriver.exe");
		
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://empowertrackerdev.thinkhts.com:4000/login");
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		//LOGIN INTO THE APPLICATION AND NAVIGATE TO TRACKER SECTION.
		driver.findElement(By.id("email")).sendKeys("super_admin@healthtechsolutions.com");
		driver.findElement(By.id("password")).sendKeys("pass@1234");
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		driver.findElement(By.xpath("//a[text()='Tracker']")).click();
		
		driver.findElement(By.xpath("//label[text()='Year']/..//div[@class='ui dropdown selection']")).click();
		driver.findElement(By.xpath("//div[text()='2022']")).click();
		
		driver.findElement(By.xpath("//select[@id='mco']/../..//div[@class='ui dropdown selection']")).click();
		driver.findElement(By.xpath("//div[text()='Aetna Better Health of Kentucky']")).click();
		
		driver.findElement(By.xpath("//label[text()='Frequency ']/..//div[@class='ui selection dropdown']")).click();
		driver.findElement(By.xpath("//div[text()='Monthly']")).click();
		
		List<WebElement> notsubmit = driver.findElements(By.xpath("//table//tbody/tr[1]/td/a"));
		
		for(WebElement val : notsubmit)
		{
			if(val.getAttribute("class").equalsIgnoreCase("close-x"))
			{
				System.out.println(val.getAttribute("class"));
			}
			else
			{
				List<WebElement> criterianotsatisfied = driver.findElements(By.xpath("//table//tbody//tr[1]/td/i"));
				
				for(WebElement val1 : criterianotsatisfied)
				{
					if(val1.getAttribute("class").equalsIgnoreCase("exclamation triangle yellow icon checkCircleSubmission2"))
					{
						System.out.println(val1.getAttribute("class"));
					}
					else
					{
						break;
					}
			}
		}
		}
		/*List<WebElement> criterianotsatisfied = driver.findElements(By.xpath("//table//tbody//tr[1]/td/i"));
		
		for(WebElement val1 : criterianotsatisfied)
		{
			if(val1.getAttribute("class").equalsIgnoreCase("exclamation triangle yellow icon checkCircleSubmission2"))
			{
				System.out.println(val1.getAttribute("class"));
			}
			else
			{
				break;
			}
		}*/
		driver.quit();
	}

}
