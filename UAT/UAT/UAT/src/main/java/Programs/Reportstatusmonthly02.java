package Programs;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Reportstatusmonthly02 {
	
	static WebDriver driver;
	
	public static void tracker1(int month)
	{
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		boolean flag = true;
		while(flag==true)
		{
			try {
				List<WebElement> col = driver.findElements(By.xpath("//table[@id='tracker']//tr/td[1]"));
				int len = col.size();
				for(int i=1;i<=len;i++)
				{
					String val = driver.findElement(By.xpath("//table[@id='tracker']//tr["+i+"]/td[1]")).getText();
					//System.out.println(val);
					
						try
						{
				
						WebElement col2 = driver.findElement(By.xpath("//td[text()='"+val+"']/..//td["+month+"]/a"));
						System.out.println(val+"   "+col2.getAttribute("class"));
						}
					
					
					//table[@id='tracker']/tbody/tr/td[4]/i
					
					catch(NoSuchElementException t)
					{
						//System.out.println(t);
						try
						{
						
							WebElement col3 = driver.findElement(By.xpath("//td[text()='"+val+"']/..//td["+month+"]/i"));
							System.out.println(val+"   "+col3.getAttribute("class"));
						}
						catch(NoSuchElementException t1)
						{
							//System.out.println(t1);
							System.out.println(val+"   "+"Status not present");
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
				flag=false;
			}
		}
	}

	public static void main(String[] args) {

		System.setProperty("webdriver.edge.driver", "D:\\SeleniumWorkspace\\UAT\\UAT\\Drivers\\msedgedriver.exe");
		
		driver = new EdgeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://empowertrackerdev.thinkhts.com:4000/login");
		
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		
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
		driver.findElement(By.xpath("//div[text()='Quarterly']")).click();
		
		tracker1(4);
		
		driver.quit();
	}

}
