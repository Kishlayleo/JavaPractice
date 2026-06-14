package Programs;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TableData1 {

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
		
		boolean flag = true;
		boolean flag1=true;
		while(flag==true)
		{
			
			List<WebElement> col = driver.findElements(By.xpath("//table[@id='document-table']//tr/td[1]"));
			List<WebElement> col2 = driver.findElements(By.xpath("//table[@id='document-table']//tr/td[2]"));
			
			for(WebElement cols : col)
			{
				System.out.println(cols.getText());
			}
			for(WebElement cols2 : col2)
			{
				System.out.println(cols2.getText());
			}
			
			try {

				js.executeScript("window.scrollBy(0,800)", "");
				//flag1 = driver.findElement(By.xpath("//a[text()='Next']")).isEnabled();
				driver.findElement(By.xpath("//a[@class='paginate_button next']")).click();
				//flag1 = driver.findElement(By.xpath("//a[text()='Next']")).isEnabled();
				
			}

			catch(Throwable t)
			{
				System.out.println(t.getMessage());
				flag1 = false;
				flag=flag1;

			}
			//flag = driver.findElement(By.linkText("Next")).isEnabled();
		}
		driver.quit();
		
	}//table[@id='document-table']//tr/td[2] - col2
	//table[@id='document-table']//tr/td[1] - col1
}
