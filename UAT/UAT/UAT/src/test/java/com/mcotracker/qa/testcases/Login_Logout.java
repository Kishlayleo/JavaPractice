package com.mcotracker.qa.testcases;


import org.testng.annotations.Test;

import com.mcotracker.qa.genric.Excel;
import com.mcotracker.qa.genric.Base;
import com.mcotracker.qa.pages.Loginpage;
import com.mcotracker.qa.pages.Homepage;
import com.mcotracker.qa.pages.ReportDefinitionpage;

public class Login_Logout extends Base{
	
	
	
	@Test
	public void login() throws InterruptedException
	{
		//LOGIN INTO THE APPLICATION
		Loginpage obj = new Loginpage(driver);
		obj.username(Excel.getdata("Login_Logout", 1, 0));
		obj.password(Excel.getdata("Login_Logout", 1, 1));
		obj.loginbutton();
		Thread.sleep(3000);
		
		//LOGOUT FROM THE APPLICATION
		Homepage obj1 = new Homepage(driver);
		obj1.appClick();
		obj1.logoutClick();
		Thread.sleep(2000);
		
	}
	

}
