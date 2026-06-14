package com.mcotracker.qa.testcases;

import org.testng.annotations.Test;

import com.mcotracker.qa.genric.Base;
import com.mcotracker.qa.genric.Excel;
import com.mcotracker.qa.pages.Homepage;
import com.mcotracker.qa.pages.Loginpage;
import com.mcotracker.qa.pages.Trackerpage;
import com.mcotracker.qa.pages.Tracker_Criteriapage;
import com.mcotracker.qa.pages.Notificationpage;
import com.mcotracker.qa.pages.NotificationDetailpage;


public class CaptureEmailTime extends Base{
	
	@Test
	public void validateEmailTime() throws InterruptedException
	{
		//LOGIN INTO THE APPLICATION
		Loginpage obj = new Loginpage(driver);
		obj.username(Excel.getdata("CaptureEmailTime", 1, 0));
		obj.password(Excel.getdata("CaptureEmailTime", 1, 1));
		obj.loginbutton();
				
		//NAVIGATE TO TRACKER MENU
		Homepage obj1 = new Homepage(driver);
		obj1.trackerClick();
		
		//SELECT DROPDOWNS
		Trackerpage obj2 = new Trackerpage(driver);
		obj2.selectYear(Excel.getdata("CaptureEmailTime", 1, 2));
		obj2.selectMco(Excel.getdata("CaptureEmailTime", 1, 3));
		obj2.selectFrequency(Excel.getdata("CaptureEmailTime", 1, 4));
		obj2.selectStatus(Excel.getdata("CaptureEmailTime", 1, 5), Excel.getdata("CaptureEmailTime", 1, 6));
		
		//CLICK ON SEND REMINDER AND CAPTURE SYSTEM TIME
		Tracker_Criteriapage obj3 = new Tracker_Criteriapage(driver);
		obj3.reminderClick();
		obj3.mcoNotified();
		String sendtime = obj3.emailReminderTime();
		
		//CLICK ON APPS AND CLICK ON NOTIFICATIONS
		obj1.appClick();
		obj1.notificationClick();
		
		//CLICK ON VIEW DETAILS UNDER NOTIFICATION PAGE
		Notificationpage obj4 = new Notificationpage(driver);
		obj4.viewNotification(Excel.getdata("CaptureEmailTime", 1, 5), Excel.getdata("CaptureEmailTime", 1, 6), Excel.getdata("CaptureEmailTime", 1, 2));
		
		//CAPTURE EMAIL NOTIFICATION TIME AND VALIDATE
		NotificationDetailpage obj5 = new NotificationDetailpage(driver);
		String receivetime = obj5.captureEmailTime();
		obj5.validateEmailTime(sendtime, receivetime);
		
		//LOGOUT FROM THE APPLICATION
		obj1.appClick();
		obj1.logoutClick();
		
	}
	

}
