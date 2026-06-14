package Programs;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TableData {

	public static void main(String[] args) {

		System.setProperty("webdriver.edge.driver", "D:\\SeleniumWorkspace\\UAT\\UAT\\Drivers\\msedgedriver.exe");
		
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://empowertrackerdev.thinkhts.com:4000/login");
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		//LOGIN INTO THE APPLICATION AND NAVIGATE TO REPORT SECTION.
		driver.findElement(By.id("email")).sendKeys("super_admin@healthtechsolutions.com");
		driver.findElement(By.id("password")).sendKeys("pass@1234");
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		driver.findElement(By.linkText("Report Definitions")).click();
		
		//CHANGING THE DRIVER REFERNCE TO JAVASCRIPTEXECUTOR TO MAKE USE OF SCROLL METHODS
		JavascriptExecutor js = (JavascriptExecutor)driver;

			List<WebElement> row = driver.findElements(By.xpath("//table/tbody/tr"));
			int rowcount = row.size();
			
			//COUNTING TOTAL NUMBER OF PAGES
			List<WebElement> rownum = driver.findElements(By.xpath("//div[@id='document-table_paginate']/span/a"));
			int r = rownum.size();
			String pg = driver.findElement(By.xpath("(//div[@id='document-table_paginate']/span/a)["+r+"]")).getText();
			int total = Integer.valueOf(pg);
			System.out.println(total);
			
			
			//TRAVERSING ALL THE PAGES
			for(int page=1;page<=total;page++) 
			{
				
				try 
				{
						//TRAVERSING EACH ROW
						for(int i=1;i<=rowcount;i++)
						{
							//TRAVERSING FIRST TWO COLUMNS
							for(int j=1;j<=2;j++)
							{
								WebElement ele = driver.findElement(By.xpath("//table/tbody/tr["+i+"]/td["+j+"]"));
								System.out.print(ele.getText()+"   ");
							}
							System.out.println(" ");
							
						}
				}
				catch(Throwable t) 
				{
					
					System.out.println(t.getMessage());
					
					//TO PERFORM SCROLLING ON THE APPLICATION USING PIXELS.
					js.executeScript("window.scrollBy(0,800)", "");
					
					driver.findElement(By.linkText("Next")).click();

				}
				/*finally 
				{
					driver.findElement(By.linkText("Next")).click();
				
				}*/
			}
			driver.quit();
	}
}
