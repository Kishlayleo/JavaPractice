package com.mcotracker.qa.genric;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Excel implements Auto_Constant
{
	public static String getdata(String sheet,int row,int cellval)
	{
		String value = "";
		try 
		{
			FileInputStream fis = new FileInputStream(excel_path_new);
			Workbook wb = WorkbookFactory.create(fis);
			Cell c = wb.getSheet(sheet).getRow(row).getCell(cellval);
			value = c.toString();
		} 
		catch (IOException | EncryptedDocumentException e)
		{
			e.printStackTrace();
		}
		
		return value;
	}
	
	public static List<String> getAllRowData(String sheet,int column)
	{
		List<String> allValues = new ArrayList<>();
		try 
		{
			FileInputStream fis = new FileInputStream(excel_path_new);
			Workbook wb = WorkbookFactory.create(fis);
			int lastrownumber = wb.getSheet(sheet).getLastRowNum();
			for(int i=1;i<=lastrownumber;i++)
			{
				allValues.add(wb.getSheet(sheet).getRow(i).getCell(column).toString());
			}
		} 
		catch (IOException | EncryptedDocumentException e)
		{
			e.printStackTrace();
		}
		
		return allValues;
	}
	
	public static List<String> getAllCellData(String sheet,int row)
	{
		List<String> allValues = new ArrayList<>();
		try 
		{
			FileInputStream fis = new FileInputStream(excel_path_new);
			Workbook wb = WorkbookFactory.create(fis);
			int lastcellnumber = wb.getSheet(sheet).getRow(row).getLastCellNum();
			for(int i=1;i<lastcellnumber;i++)
			{
				allValues.add(wb.getSheet(sheet).getRow(row).getCell(i).toString());
			}
		} 
		catch (IOException | EncryptedDocumentException e)
		{
			e.printStackTrace();
		}
		
		return allValues;
	}
}
