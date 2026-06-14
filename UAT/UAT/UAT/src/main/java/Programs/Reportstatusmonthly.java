package Programs;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Reportstatusmonthly {
	
	static WebDriver driver;
	
	public static void tracker1(String month)
	{
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		
		int j,count=0;
		List<WebElement> headers = driver.findElements(By.xpath("//table//thead//tr[@class='custom-table-tr']/th"));
		for(WebElement ele : headers)
		{
			String mon = ele.getText();
			count++;
			if(mon.equals(month))
			{
				break;
			}	
			
		}
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		boolean flag = true;
		boolean flag1=true;
		while(flag==true)
		{
			try
			{
		
				List<WebElement> col = driver.findElements(By.xpath("//table[@id='tracker']//tr/td[1]"));
				int len = col.size();
				for(int i=1;i<=len;i++)
				{
					WebElement val = driver.findElement(By.xpath("//table[@id='tracker']//tr["+i+"]/td[1]"));
					System.out.println(val.getText());
				}
				for(int i=1;i<=len;i++)
				{
					try
					{
				
						WebElement col2 = driver.findElement(By.xpath("//table[@id='tracker']/tbody/tr["+i+"]/td/..//a[@data-month='"+month+"']"));
						System.out.println(col2.getAttribute("class"));
					//table[@id='tracker']/tbody/tr/td[4]/i
					}
					catch(NoSuchElementException t)
					{
						//System.out.println(t);
						try
						{
						
							WebElement col2 = driver.findElement(By.xpath("//table[@id='tracker']/tbody/tr["+i+"]/td["+count+"]/i"));
							System.out.println(col2.getAttribute("class"));
						}
						catch(NoSuchElementException t1)
						{
							//System.out.println(t1);
							System.out.println("Status not present");
						}
					}
				}
				
				WebElement next = driver.findElement(By.xpath("//a[@class='paginate_button next']"));
				js.executeScript("arguments[0].scrollIntoView(true);", next);
				next.click();
			}
			catch(NoSuchElementException t2)
			{
				//System.out.println(t2);
				flag1 = false;
				flag=flag1;
			}
		}
	}
			
	public static void main(String[] args) {

		System.setProperty("webdriver.edge.driver", "D:\\SeleniumWorkspace\\UAT\\UAT\\Drivers\\msedgedriver.exe");
		
		driver = new EdgeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://empowertrackerdev.thinkhts.com:4000/login");
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		//LOGIN INTO THE APPLICATION AND NAVIGATE TO TRACKER SECTION.
		driver.findElement(By.id("email")).sendKeys("super_admin@healthtechsolutions.com");
		driver.findElement(By.id("password")).sendKeys("pass@1234");
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		driver.findElement(By.xpath("//a[text()='Tracker']")).click();
		
		driver.findElement(By.xpath("//label[text()='Year']/..//div[@class='ui dropdown selection']")).click();
		driver.findElement(By.xpath("//div[text()='2019']")).click();
		
		driver.findElement(By.xpath("//select[@id='mco']/../..//div[@class='ui dropdown selection']")).click();
		driver.findElement(By.xpath("//div[text()='Aetna Better Health of Kentucky']")).click();
		
		driver.findElement(By.xpath("//label[text()='Frequency ']/..//div[@class='ui selection dropdown']")).click();
		driver.findElement(By.xpath("//div[text()='Monthly']")).click();
		
		tracker1("May");
		
		driver.quit();
	}//*[@id="tracker"]/tbody/tr[1]/td[5]/a
	//*[@id="tracker"]/tbody/tr[5]/td[4]/i
	//td[text()='Report B']/..//td[5]/a

}
