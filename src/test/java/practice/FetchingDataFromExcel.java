package practice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import genericUtility.ExcelUtility;

public class FetchingDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub

//		FileInputStream fis = new FileInputStream("C:\\Users\\hp\\OneDrive\\Documents\\TestData.xlsx");
//		Workbook wb = WorkbookFactory.create(fis);
		ExcelUtility eutil = new ExcelUtility();
		String value1 = eutil.getDataFromExcel("Actors", 2, 1);
		String Value2 = eutil.getDataFromExcel("Cartoon", 4, 2);
		System.out.println(value1);
		System.out.println(Value2);
		
//		Sheet sh = wb.getSheet("Actors"); 
//		Row r = sh.getRow(2); 
//		Cell c =r.getCell(3);
//		 
//		String value = c.getStringCellValue(); 
//		System.out.println(value);
//		Cell c2 = wb.getSheet("Cartoon").getRow(2).getCell(1); 
//		String value2 = c2.getStringCellValue(); 
//		System.out.println(value2);
	

	}

}
