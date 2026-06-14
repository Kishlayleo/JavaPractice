package com.mcotracker.qa.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.mcotracker.qa.genric.TestBaseAll;

public class ReportDefinitionpage extends TestBaseAll{

	public ReportDefinitionpage(WebDriver driver) 
	{
		super(driver);
	}
	
	@FindBy(xpath="//a[text()='Home']")
	public WebElement home;
	
	@FindBy(xpath="//td[text()='Annually report']/..//a[@class='delete-document']")
	public WebElement deleteicon;
	
	@FindBy(xpath="//button[text()='Yes, Disable it!']")
	public WebElement disablebutton;
	
	@FindBy(xpath="//h2[text()='Document was disabled successfully !!']")
	public WebElement disablemessage;
	
	@FindBy(xpath="//p[text()='InActive']")
	public WebElement inactive;
	
	@FindBy(xpath="//td[text()='Annually report']/..//a[@class='enable-document']")
	public WebElement enableicon;
	
	@FindBy(xpath="//button[text()='Yes, Enable it!']")
	public WebElement enablebutton;
	
	@FindBy(xpath="//h2[text()='Document was enabled successfully !!']")
	public WebElement enablemessage;
	
	public void deleteIcon()
	{
		deleteicon.click();
	}
	public void disableButton()
	{
		disablebutton.click();
	}
	public void disableMessage()
	{
		String message = disablemessage.getText();
		System.out.println(message);
	}
	public void pageInactive()
	{
		inactive.click();
	}
	public void enableIcon()
	{
		enableicon.click();
	}
	public void enableButton()
	{
		enablebutton.click();
	}
	public void enableMessage()
	{
		String message = enablemessage.getText();
		System.out.println(message);
	}
	public void homeClick()
	{
		home.click();
	}
	
	
	JavascriptExecutor js = (JavascriptExecutor)driver;
	
	boolean flag = true;
	boolean flag1=true;
	
	public void reportFrequency()
	{
		while(flag==true)
			{
				List<WebElement> rowcount = driver.findElements(By.xpath("//table[@id='document-table']//tr"));
				int len = rowcount.size();
				
				for(int i=2;i<len;i++)
				{
					WebElement col1 = driver.findElement(By.xpath("//table[@id='document-table']//tr["+i+"]/td[1]"));
					WebElement col2 = driver.findElement(By.xpath("//table[@id='document-table']//tr["+i+"]/td[2]"));
					System.out.println(col1.getText()+"   "+col2.getText());
				}
				
				try {

					WebElement next = driver.findElement(By.xpath("//a[@class='paginate_button next']"));
					js.executeScript("arguments[0].scrollIntoView(true);", next);
					next.click();
					
				}

				catch(NoSuchElementException t)
				{
					System.out.println(t);
					flag1 = false;
					flag=flag1;
				}
			}
	}
}
