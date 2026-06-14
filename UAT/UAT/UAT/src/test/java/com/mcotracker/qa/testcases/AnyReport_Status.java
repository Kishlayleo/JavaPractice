package com.mcotracker.qa.testcases;

import org.testng.annotations.Test;

import com.mcotracker.qa.genric.Base;
import com.mcotracker.qa.genric.Excel;
import com.mcotracker.qa.pages.Homepage;
import com.mcotracker.qa.pages.Loginpage;
import com.mcotracker.qa.pages.Trackerpage;

public class AnyReport_Status extends Base{
	
	@Test
	public void reportStatus() throws InterruptedException
	{
		//LOGIN INTO THE APPLICATION
		Loginpage obj = new Loginpage(driver);
		obj.username(Excel.getdata("AnyReport_Status", 1, 0));
		obj.password(Excel.getdata("AnyReport_Status", 1, 1));
		obj.loginbutton();
		Thread.sleep(2000);
		
		//NAVIGATE TO TRACKER MENU
		Homepage obj1 = new Homepage(driver);
		obj1.trackerClick();
		Thread.sleep(2000);
		
		//CAPTURING REPORT STATUS UNDER TRACKER PAGE
		Trackerpage obj2 = new Trackerpage(driver);
		obj2.selectYear(Excel.getdata("AnyReport_Status", 1, 2));
		obj2.selectMco(Excel.getdata("AnyReport_Status", 1, 3));
		obj2.selectFrequency(Excel.getdata("AnyReport_Status", 1, 4));
		obj2.fetchReport(Excel.getdata("AnyReport_Status", 1, 5));
		obj2.reportStatus(Excel.getdata("AnyReport_Status", 1, 5));
		
		//LOGOUT FROM THE APPLICATION
		obj1.appClick();
		obj1.logoutClick();
		
	}
	

}
