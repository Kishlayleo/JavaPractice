package com.mcotracker.qa.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.mcotracker.qa.genric.Excel;
import com.mcotracker.qa.genric.Scroll;
import com.mcotracker.qa.genric.TestBaseAll;

public class Trackerpage extends TestBaseAll{

	public Trackerpage(WebDriver driver) 
	{
		super(driver);	
	}
	
	@FindBy(xpath="//a[text()='Home']")
	public WebElement home;
	
	@FindBy(xpath="//label[text()='Year']/..//div[@class='ui dropdown selection']")
	public WebElement yeardrop;
	
	@FindBy(xpath="//select[@id='mco']/../..//div[@class='ui dropdown selection']")
	public WebElement mcodrop;
	
	@FindBy(xpath="//label[text()='Frequency ']/..//div[@class='ui selection dropdown']")
	public WebElement frequencydrop;
	
	@FindBy(xpath="//a[@class='paginate_button next']")
	public WebElement nextbutton;
	
	public void nextClick()
	{
		Scroll.scrollHorizontalToElement(driver, nextbutton);
		nextbutton.click();
	}
	public void homeClick()
	{
		home.click();
	}
	
	public void selectYear(String year)
	{
		yeardrop.click();
		WebElement yearoptions = driver.findElement(By.xpath("//div[text()='"+year+"']"));
		yearoptions.click();
	}
	public void selectMco(String mco)
	{
		mcodrop.click();
		WebElement mcooptions = driver.findElement(By.xpath("//div[text()='"+mco+"']"));
	    mcooptions.click();
	}
	public void selectFrequency(String freq)
	{
	    frequencydrop.click();  
	    WebElement freqoptions = driver.findElement(By.xpath("//div[text()='"+freq+"']"));
		freqoptions.click();
	}
	public void selectStatus(String report, String month)
	{
		driver.findElement(By.xpath("//td[text()='"+report+"']/..//a[@data-month='"+month+"']")).click();
	}
	public void fetchReport(String report)
	{
		boolean flag = true;
			while(flag==true)
			{
				try
				{

					String reportname = driver.findElement(By.xpath("//td[text()='"+report+"']")).getText();
					System.out.println(reportname);
					break;
				}
				catch(NoSuchElementException e)
				{
					try
					{
						nextClick();
					}
					catch(NoSuchElementException e1)
					{
						flag=false;
					}
				}
			}
	}
	
	public void reportStatus(String repo)
	{
		List<WebElement> cells = driver.findElements(By.xpath("//table/tbody/tr[1]/td"));
		int len = cells.size();
		
		for(int i=3;i<=len;i++)
		{
			try
			{
					WebElement val1 = driver.findElement(By.xpath("//td[text()='"+repo+"']/..//td["+i+"]/a"));
					System.out.print(val1.getAttribute("class")+"  ");
			}

			catch(NoSuchElementException t1)
			{
				//System.out.println(t1);
				try
				{
				
						WebElement val2 = driver.findElement(By.xpath("//td[text()='"+repo+"']/..//td["+i+"]/i"));
						System.out.print(val2.getAttribute("class")+"  ");
				}
				catch(NoSuchElementException t2)
				{
					//System.out.println(t2);
					System.out.println("Status not present");

				}
			}
		}
	}
	
	public void monthAllStatus(String month)
	{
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
				nextClick();
			}
			catch(NoSuchElementException t2)
			{
				//System.out.println(t2);
				flag=false;
			}
		}
	}
}
		
	
	
