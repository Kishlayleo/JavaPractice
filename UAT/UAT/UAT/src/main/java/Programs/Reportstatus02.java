package Programs;

import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Reportstatus02 {
	
	static int indexofreport;
	static WebDriver driver;
	
	public static void tracker1(String year, String mco, String freq, String repo) throws InterruptedException
	{
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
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
				int rowcount = driver.findElements(By.xpath("//table//tbody//tr")).size();
				System.out.println(rowcount);
				
				//driver.findElement(By.xpath("//table//tbody//tr/td['"+repo+"']"));
				for(int i=1;i<=rowcount;i++)
				{
					String reportname = driver.findElement(By.xpath("//table//tbody//tr["+i+"]/td[1]")).getText();
					if(reportname.equalsIgnoreCase(repo))
					{
						System.out.println(reportname);
						indexofreport = i;
						System.out.println(indexofreport);
						break;
					}
				}
			}
		    catch(Throwable t)
			{
				//System.out.println(t.getMessage());
				try
				{
					js.executeScript("window.scrollBy(0,800)", "");
					driver.findElement(By.xpath("//a[@class='paginate_button next']")).click();
				}
				catch(Throwable t2)
				{
					//System.out.println(t.getMessage());
					flag1 = false;
					flag=flag1;
				}
			}
		}
		
		
		if(freq.equalsIgnoreCase("Monthly"))
		{
			cellCount();
		}
		
		else if(freq.equalsIgnoreCase("Quarterly"))
		{
			
				cellCount();
			
			
		}
			
			else if(freq.equalsIgnoreCase("Semi-Annually"))
			{
				
					cellCount();
				
			}
		
			else if(freq.equalsIgnoreCase("Annually"))
			{
				
					cellCount();
				
			}
	}
	public static void cellCount()
	{
		List<WebElement> cells = driver.findElements(By.xpath("//table/tbody/tr[1]/td"));
		int len = cells.size();
		
		for(int i=3;i<=len;i++)
		{
			try
			{
					WebElement val1 = driver.findElement(By.xpath("//table//tbody/tr["+indexofreport+"]/td["+i+"]/a"));
					System.out.print(val1.getAttribute("class")+"  ");
			}

			catch(Throwable t)
			{
				//System.out.println(t.getMessage());
				try
				{
				
						WebElement val2 = driver.findElement(By.xpath("//table//tbody/tr["+indexofreport+"]/td["+i+"]/i"));
						System.out.print(val2.getAttribute("class")+"  ");
				}
				catch(Throwable t1)
				{
					//System.out.println(t1.getMessage());

				}
			}
		}
	}
	
	public static void main(String[] args) throws InterruptedException {
		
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

	
		tracker1("2022", "Aetna Better Health of Kentucky", "Monthly", "Report2 Added");
		//cellCount();
		
		driver.quit();
		
	}//table//tbody/tr[3]/td[3]//i[@data-doc-id='6209ea270bed1305a3f8fe32']

}
