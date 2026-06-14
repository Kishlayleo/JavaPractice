package com.mcotracker.qa.pages;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.mcotracker.qa.genric.Scroll;
import com.mcotracker.qa.genric.TestBaseAll;

public class SubmissionLibrary extends TestBaseAll{

	public SubmissionLibrary(WebDriver driver) 
	{
		super(driver);
	}
	
	@FindBy(xpath="//select[@id='mco']/../..//div[@class='ui dropdown selection']")
	public WebElement mcodrop;
	
	@FindBy(xpath="//input[@type='search']")
	public WebElement search;
	
	@FindBy(xpath="//a[@class='paginate_button next']")
	public WebElement nextbutton;
	
	public void nextClick()
	{
		Scroll.scrollHorizontalToElement(driver, nextbutton);
		nextbutton.click();
	}
	
	public void selectMco(String mco)
	{
		mcodrop.click();
		WebElement mcooptions = driver.findElement(By.xpath("//div[text()='"+mco+"']"));
	    mcooptions.click();
	}
	public void searchText(String report)
	{
		search.sendKeys(report);
	}
	public void datesForTrackUntrack()
	{
		 List<String> date1 = new ArrayList();
		 List<String> date2 = new ArrayList();
		 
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
			
				nextClick();
			}
			catch(NoSuchElementException t1)
			{
				//System.out.println(t1);
				flag=false;
			}
		}
		
			System.out.println("untracked"+"  "+date1);

			System.out.println("tracked"+"  "+date2);
	}
	

}
