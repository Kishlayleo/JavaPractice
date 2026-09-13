package com.orangehrm.qa.generic;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Excel implements AutoConstant{
	
	
	public static String getData(String sheet, int row, int cell)
	{
		String value = "";
		try
		{
			FileInputStream fis = new FileInputStream(excel_path);
			Workbook wb = WorkbookFactory.create(fis);
			Cell c = wb.getSheet(sheet).getRow(row).getCell(cell);
			
			value = c.toString();
		}
		catch (IOException | EncryptedDocumentException e)
		{
			e.printStackTrace();
		}
		return value;
	}

}
