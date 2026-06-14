package com.mcotracker.qa.testcases;

import org.testng.annotations.Test;

import com.mcotracker.qa.genric.Base;
import com.mcotracker.qa.genric.Excel;
import com.mcotracker.qa.pages.Homepage;
import com.mcotracker.qa.pages.Loginpage;
import com.mcotracker.qa.pages.SubmissionLibrary;

public class TrackedUntracked extends Base{
	
	@Test
	public void datesTrackUntrack() throws InterruptedException
	{
		//LOGIN INTO THE APPLICATION
		Loginpage obj = new Loginpage(driver);
		obj.username(Excel.getdata("TrackedUntracked", 1, 0));
		obj.password(Excel.getdata("TrackedUntracked", 1, 1));
		obj.loginbutton();
		
		//NAVIGATE TO THE SUBMISSION LIBRARY MENU
		Homepage obj1 = new Homepage(driver);
		obj1.libraryClick();
		
		//SELECT MCO AND SEARCH REPORT 
		SubmissionLibrary obj2 = new SubmissionLibrary(driver);
		obj2.selectMco(Excel.getdata("TrackedUntracked", 1, 2));
		obj2.searchText(Excel.getdata("TrackedUntracked", 1, 3));
		
		//CAPTURE DATES FOR TRACKED AND UNTRACKED STATUS
		obj2.datesForTrackUntrack();
		
		//LOGOUT FROM THE APPLICATION
		obj1.appClick();
		obj1.logoutClick();
	}

}
