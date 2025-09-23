package Scenarios;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class DataBackToExcelFileFromProperty {

	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("D:\\User\\Desktop\\ExcelFile\\DataBook1.txt");
		Properties prop=new Properties();
		prop.load(fis);
		
		String BROWSER = prop.getProperty("browser");
		String URL = prop.getProperty("url");
		String USERNAME = prop.getProperty("username");
		String PASSWORD = prop.getProperty("password");
		
		FileInputStream fis1=new FileInputStream("D:\\User\\Desktop\\ExcelFile\\Excel1.xlsx");
		Workbook wb=WorkbookFactory.create(fis1);
		Sheet sh=wb.getSheet("Sheet1"); 
		
		Row row = sh.getRow(1);
		if(row==null) {
			row=sh.createRow(1);
		}
		
		
		row.createCell(0).setCellValue(BROWSER);
		row.createCell(1).setCellValue(URL);
		row.createCell(2).setCellValue(USERNAME);
		row.createCell(3).setCellValue(PASSWORD);
		
		
		FileOutputStream fos = new FileOutputStream("D:\\User\\Desktop\\ExcelFile\\Excel1.xlsx");
        wb.write(fos);
        fos.close();
        wb.close();
        fis1.close();
        fis.close();
        System.out.println("Successful");
        
		
	
		

	}

}
