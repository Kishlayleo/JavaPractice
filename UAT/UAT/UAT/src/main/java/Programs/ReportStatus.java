package Programs;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class ReportStatus {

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
		
		/*List<WebElement> headers = driver.findElements(By.xpath("//table[@class='table ui striped sortable dataTable no-footer']//th"));
		
		for(WebElement ele : headers)
		{
			System.out.print(ele.getText()+"      ");
		}
		System.out.println();*/
		List<WebElement> firstrow = driver.findElements(By.xpath("//table//tbody/tr[1]/td/a"));
		
		for(WebElement ele : firstrow)
		{
			String data = ele.getText();
			
			if(data.isEmpty())
			{
				String status = ele.getAttribute("class");
				System.out.print(status+"  ");
			}
			else
			{
				System.out.print(data+"  ");
			}
		}
		
		List<WebElement> firstrow1 = driver.findElements(By.xpath("//table//tbody/tr[1]/td/i"));
		
		for(WebElement ele1 : firstrow1)
		{
			String data = ele1.getAttribute("class")	;	
				//String status = ele.getAttribute("class");
				System.out.print(data+" ");
		}
		
		driver.quit();
		
	//table[@id='ABC']/thead/tr/th
	//table[@id='ABC']/thead/tr/th[text()='textvalue']/preceding-sibling::th - Particular headers and the headers before it.

	}

}
