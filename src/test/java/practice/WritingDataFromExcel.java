package practice;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import genericUtility.ExcelUtility;

public class WritingDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		
		ExcelUtility eutil = new ExcelUtility();
		eutil.writeDataToExcel("Cars", 0, 0, "Tata");
		
//		FileInputStream fis = new FileInputStream("C:\\Users\\hp\\OneDrive\\Documents\\TestData.xlsx");
//		Workbook wb = WorkbookFactory.create(fis);
//		Sheet sh = wb.createSheet("Cars");
//		Row r = sh.createRow(2);
//		Cell c =r.createCell(2);
//		c.setCellValue("Hyundai");
//		FileOutputStream fos = new FileOutputStream("C:\\Users\\hp\\OneDrive\\Documents\\TestData.xlsx");
//		wb.write(fos);

	}

}
