package com.mcotracker.qa.testcases;

import org.testng.annotations.Test;

import com.mcotracker.qa.genric.Base;
import com.mcotracker.qa.genric.Excel;
import com.mcotracker.qa.pages.Homepage;
import com.mcotracker.qa.pages.Loginpage;
import com.mcotracker.qa.pages.ReportDefinitionpage;


public class ReportFrequency extends Base{
	
	@Test
	public void reportFrequency() throws InterruptedException
	{
		//LOGIN INTO THE APPLICATION
		Loginpage obj = new Loginpage(driver);
		obj.username(Excel.getdata("ReportFrequency", 1, 0));
		obj.password(Excel.getdata("ReportFrequency", 1, 1));
		obj.loginbutton();
		Thread.sleep(2000);
		
		//NAVIGATE TO THE REPORT DEFINITIONS MENU
		Homepage obj1 = new Homepage(driver);
		obj1.reportClick();
		Thread.sleep(2000);
		
		//CAPTURING REPORTS AND RESPECTIVE FREQUENCY
		ReportDefinitionpage obj2 = new ReportDefinitionpage(driver);
		obj2.reportFrequency();
		
		//LOGOUT FROM THE APPLICATION
		obj1.appClick();
		obj1.logoutClick();
	}
	

}
