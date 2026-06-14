package Programs;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class ReportStatus1 {
	
	WebDriver driver;
	@FindAll({@FindBy(xpath="//table//tbody/tr[1]/td/a"), @FindBy(xpath="//table//tbody/tr[1]/td/i")})
	
	
	private List<WebElement> status;
	
	public ReportStatus1()
	{
		System.setProperty("webdriver.edge.driver", "D:\\SeleniumWorkspace\\UAT\\UAT\\Drivers\\msedgedriver.exe");
		
		driver = new EdgeDriver();
		//driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		PageFactory.initElements(driver, this);
		
	}
	
	@Test
	public void abc()
	{
		//System.setProperty("webdriver.edge.driver", "D:\\SeleniumWorkspace\\UAT\\UAT\\Drivers\\msedgedriver.exe");
		

		//WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://empowertrackerdev.thinkhts.com:4000/login");
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		//PageFactory.initElements(driver, ReportStatus1.class);
		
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
		
		List<WebElement> headers = driver.findElements(By.xpath("//table[@class='table ui striped sortable dataTable no-footer']//th"));
		
		for(WebElement ele : headers)
		{
			System.out.print(ele.getText()+"     ");
		}
		System.out.println();
		int count=1;

		List<WebElement> row1 = driver.findElements(By.xpath("//table/tbody/tr[1]/td"));
		
		
		for(WebElement ele1 : row1)
		{
			if(count>=1&&count<=2)
			{
				System.out.print(ele1.getText());
				count++;
			}
			else
			{
				ele1 = (WebElement) status;
				System.out.print( ele1.getAttribute("class")+"    ");
			}

		}
		driver.quit();
	}
	

}
