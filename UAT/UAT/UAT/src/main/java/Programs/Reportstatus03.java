package Programs;

import java.util.List;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;


public class Reportstatus03 {
	
	static WebDriver driver;
	static String report;
	
	public static void tracker1(String year, String mco, String freq, String repo) throws InterruptedException
	{
		report = repo;
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		
		driver.findElement(By.xpath("//label[text()='Year']/..//div[@class='ui dropdown selection']")).click();
		WebElement yearoptions = driver.findElement(By.xpath("//div[text()='"+year+"']"));
		yearoptions.click();
		
		driver.findElement(By.xpath("//select[@id='mco']/../..//div[@class='ui dropdown selection']")).click();
	    WebElement mcooptions = driver.findElement(By.xpath("//div[text()='"+mco+"']"));
	    mcooptions.click();
	    
	    driver.findElement(By.xpath("//label[text()='Frequency ']/..//div[@class='ui selection dropdown']")).click();
		WebElement freqoptions = driver.findElement(By.xpath("//div[text()='"+freq+"']"));
		freqoptions.click();
		Thread.sleep(2000);
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		boolean flag = true;
		boolean flag1=true;
		while(flag==true)
		{
			try
			{
				String reportname = driver.findElement(By.xpath("//td[text()='"+repo+"']")).getText();
				System.out.println(reportname);
				break;
				
			}
			catch(NoSuchElementException t)
			{
				//System.out.println(t);
				
				try
				{
					WebElement next = driver.findElement(By.xpath("//a[@class='paginate_button next']"));
					js.executeScript("arguments[0].scrollIntoView(true);", next);
					next.click();
					
				}
				catch(NoSuchElementException t1)
				{
					//System.out.println(t1);
					flag1 = false;
					flag=flag1;
				}
			}
		}
		cellCount();
	}
	
	public static void cellCount()
	{
		List<WebElement> cells = driver.findElements(By.xpath("//table/tbody/tr[1]/td"));
		int len = cells.size();
		
		for(int i=3;i<=len;i++)
		{
			try
			{
					WebElement val1 = driver.findElement(By.xpath("//td[text()='"+report+"']/..//td["+i+"]/a"));
					System.out.print(val1.getAttribute("class")+"  ");
			}

			catch(NoSuchElementException t1)
			{
				//System.out.println(t.getMessage());
				try
				{
				
						WebElement val2 = driver.findElement(By.xpath("//td[text()='"+report+"']/..//td["+i+"]/i"));
						System.out.print(val2.getAttribute("class")+"  ");
				}
				catch(NoSuchElementException t2)
				{
					//System.out.println(t1.getMessage());

				}
			}
		}
	}

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.edgedriver().setup();
		driver = new EdgeDriver();

		System.setProperty("webdriver.edge.driver", "D:\\SeleniumWorkspace\\UAT\\UAT\\Drivers\\msedgedriver.exe");
		
	//	driver = new EdgeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://empowertrackerdev.thinkhts.com:4000/login");
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		//LOGIN INTO THE APPLICATION AND NAVIGATE TO TRACKER SECTION.
		driver.findElement(By.id("email")).sendKeys("super_admin@healthtechsolutions.com");
		driver.findElement(By.id("password")).sendKeys("pass@1234");
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		driver.findElement(By.xpath("//a[text()='Tracker']")).click();

	
		tracker1("2022", "Aetna Better Health of Kentucky", "Monthly", "ReportAA");
		
		driver.quit();
	}
	//td[text()='AB-09_Criteria Failure Test Report']/..//td[5]/a - for traversing each cell of a report

}
