package com.mcotracker.qa.testcases;

import org.testng.annotations.Test;

import com.mcotracker.qa.genric.Base;
import com.mcotracker.qa.genric.Excel;
import com.mcotracker.qa.pages.Homepage;
import com.mcotracker.qa.pages.Loginpage;
import com.mcotracker.qa.pages.ReportDefinitionpage; 

public class ActiveInactive_Popup extends Base{
	
	@Test
	public void capturePopup() throws InterruptedException
	{
		//LOGIN INTO THE APPLICATION
		Loginpage obj = new Loginpage(driver);
		obj.username(Excel.getdata("ActiveInactive_Popup", 1, 0));
		obj.password(Excel.getdata("ActiveInactive_Popup", 1, 1));
		obj.loginbutton();
		
		//NAVIGATE TO REPORT DEFINITIONS MENU
		Homepage obj1 = new Homepage(driver);
		obj1.reportClick();
		
		//CAPTURING ENABLED AND DISABLED MESSAGE
		ReportDefinitionpage obj2 = new ReportDefinitionpage(driver);
		obj2.deleteIcon();
		Thread.sleep(2000);
		obj2.disableButton();
		obj2.disableMessage();
		Thread.sleep(2000);
		obj2.pageInactive();
		Thread.sleep(2000);
		obj2.enableIcon();
		Thread.sleep(2000);
		obj2.enableButton();
		obj2.enableMessage();
		Thread.sleep(2000);
		
		//LOGOUT FROM THE APPLICATION
		obj1.appClick();
		obj1.logoutClick();
	}

}
