package Programs;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class SubmissionLibrary {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.edge.driver", "D:\\SeleniumWorkspace\\UAT\\UAT\\Drivers\\msedgedriver.exe");
		
		WebDriver driver = new EdgeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://empowertrackerdev.thinkhts.com:4000/login");
		
		driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
		
		//LOGIN INTO THE APPLICATION AND NAVIGATE TO SUBMISSION LIBRARY SECTION.
		driver.findElement(By.id("email")).sendKeys("super_admin@healthtechsolutions.com");
		driver.findElement(By.id("password")).sendKeys("pass@1234");
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		driver.findElement(By.xpath("//a[text()='Submission Library ']")).click();
		
		String report = "Original Claims Processed_MONTHLY";
		driver.findElement(By.xpath("//input[@type='search']")).sendKeys(report);
		Thread.sleep(2000);
		
		 List<String> date1 = new ArrayList();
		 List<String> date2 = new ArrayList();
		 
		JavascriptExecutor js = (JavascriptExecutor)driver;
		boolean flag = true;
		while(flag==true)
		{
			try 
			{
				List<WebElement> rows = driver.findElements(By.xpath("//table//tbody/tr"));
				int len = rows.size();
				
				for(int i=1;i<=len;i++)
				{
					try
					{
						String status = driver.findElement(By.xpath("//tr["+i+"]//td[text()='UNTRACKED']")).getText();
						String report1 = driver.findElement(By.xpath("//tr["+i+"]//td[1]")).getText();
						
						Pattern p = Pattern.compile("[^\\d]*[\\d]+[^\\d]+([\\d]+)");
						Matcher m = p.matcher(report1);
						
						 if (m.find()) 
						 {
							 date1.add(m.group(1));
						 }
							 
					}
					catch(NoSuchElementException t)
					{
							//System.out.println(t);
							String status = driver.findElement(By.xpath("//tr["+i+"]//td[text()='TRACKED  ']")).getText();
							String report2 = driver.findElement(By.xpath("//tr["+i+"]//td[1]")).getText();
							
							Pattern p = Pattern.compile("[^\\d]*[\\d]+[^\\d]+([\\d]+)");
							Matcher m = p.matcher(report2);
							
							 if (m.find()) 
							 {
								date2.add(m.group(1));
							 }
					}
				}
			
				WebElement next = driver.findElement(By.xpath("//a[@class='paginate_button next']"));
				js.executeScript("arguments[0].scrollIntoView(true);", next);
				next.click();
			}
			catch(NoSuchElementException t1)
			{
				//System.out.println(t1);
				flag=false;
			}
		}
		
			System.out.println("untracked"+"  "+date1);

			System.out.println("tracked"+"  "+date2);
		
		driver.quit();
	}

}
