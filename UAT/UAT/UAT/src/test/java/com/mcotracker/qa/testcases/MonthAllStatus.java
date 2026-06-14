package com.mcotracker.qa.testcases;

import org.testng.annotations.Test;

import com.mcotracker.qa.genric.Base;
import com.mcotracker.qa.genric.Excel;
import com.mcotracker.qa.pages.Homepage;
import com.mcotracker.qa.pages.Loginpage;
import com.mcotracker.qa.pages.Trackerpage;

public class MonthAllStatus extends Base{
	
	@Test
	public void monthAllStatus() throws InterruptedException
	{
		//LOGIN INTO THE APPLICATION
		Loginpage obj = new Loginpage(driver);
		obj.username(Excel.getdata("MonthAllStatus", 1, 0));
		obj.password(Excel.getdata("MonthAllStatus", 1, 1));
		obj.loginbutton();
						
		//NAVIGATE TO TRACKER MENU
		Homepage obj1 = new Homepage(driver);
		obj1.trackerClick();
		
		//SELECT DROPDOWNS
		Trackerpage obj2 = new Trackerpage(driver);
		obj2.selectYear(Excel.getdata("MonthAllStatus", 1, 2));
		obj2.selectMco(Excel.getdata("MonthAllStatus", 1, 3));
		obj2.selectFrequency(Excel.getdata("MonthAllStatus", 1, 4));
		
		//CAPTURING MONTH ALL STATUS
		obj2.monthAllStatus(Excel.getdata("MonthAllStatus", 1, 5));
		
		//LOGOUT FROM THE APPLICATION
		obj1.appClick();
		obj1.logoutClick();
	}

}
