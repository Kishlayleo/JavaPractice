package com.mcotracker.qa.genric;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;

public class calendar 
{
	public static String getCurrentDate()
	{
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		LocalDateTime now = LocalDateTime.now();
		return dtf.format(now).toString();
	}
	
	public static String getDate()
	{
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("MMMM dd,yyyy");
		LocalDateTime now = LocalDateTime.now();
		System.out.println(dtf.format(now).toString());
		return dtf.format(now).toString();
	}
	
	public static int getPreviousYear()
	{
		LocalDateTime now = LocalDateTime.now();
		return now.getYear()-1;
	}
	
	public static int getCurrentWeek()
	{
		Calendar c = Calendar. getInstance();
	//	System.out.println("Week in Year: " + c.get(Calendar.WEEK_OF_YEAR));
	//	System.out.println(Calendar.getInstance().getActualMaximum(Calendar.WEEK_OF_YEAR));
	    return c.get(Calendar.WEEK_OF_YEAR);
	}
	
	public static int getCurrentMonth()
	{
		LocalDateTime now = LocalDateTime.now();
		return now.getMonthValue();
	}
	
	public static int getCurrentQuarter()
	{	
		LocalDateTime now = LocalDateTime.now();
		int month = now.getMonthValue();
		int currentQuarter = 0;
		if(month>=4 && month<=6)
		{
			currentQuarter = 2;
		}
		else if(month>=7 && month<=9)
		{
			currentQuarter = 1;
		}
		
		else if(month>=10 && month<=12)
		{
			currentQuarter = 3;
		}
		
		else if(month>0 && month<=3)
		{
			currentQuarter = 4;
		}
		return currentQuarter;
	}
	
	public static Date convertStrToDate(String str) 
	{
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Date date1 = null;
		try 
		{
			date1 = sdf.parse(str);
		} 
		catch (ParseException e) 
		{
			e.printStackTrace();
		}
		return date1;
	}
	
	public static int compareDate(Date d1,Date d2)
	{
		return d2.compareTo(d1);
	}
}
