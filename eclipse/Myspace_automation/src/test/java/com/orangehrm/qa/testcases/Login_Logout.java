package com.orangehrm.qa.testcases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import com.orangehrm.qa.generic.TestBase;
import com.orangehrm.qa.pages.Loginpage;

public class Login_Logout extends TestBase{
	
	@Test
	public void login() throws InterruptedException
	{
		Loginpage obj = new Loginpage(driver);
		obj.username();
		obj.password();
		obj.loginbutton();
		Thread.sleep(2000);
	}

}
