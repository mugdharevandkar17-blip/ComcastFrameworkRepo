package Scenarios;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class DataBackToPropertyFileFromExcel {

	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("D:\\User\\Desktop\\ExcelFile\\DataBook.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("Sheet1"); 
		Row row = sh.getRow(1);
		String BROWSER = row.getCell(0).getStringCellValue();
		String URL = row.getCell(1).getStringCellValue();
		String USERNAME = row.getCell(2).getStringCellValue();
		String PASSWORD = row.getCell(3).getStringCellValue();

		wb.close();
		
		FileInputStream fis1=new FileInputStream("D:\\User\\Desktop\\ExcelFile\\retuenback.properties");
		
		 Properties prop = new Properties();
		 prop.load(fis1);
		 fis1.close();
	        prop.setProperty("BROWSER", BROWSER);
	        prop.setProperty("URL", URL);
	        prop.setProperty("USRNAME", USERNAME);
	        prop.setProperty("PASSWORD", PASSWORD);
		
	        FileOutputStream fos = new FileOutputStream("D:\\User\\Desktop\\ExcelFile\\retuenback.properties");
	        prop.store(fos, "Data written from excel");
	        fos.close();
	        System.out.println("Done");
		
		
		

	}

}
