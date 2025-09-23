package datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcelTest {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		//step1: get the excel path location and java object of the physical Excelfile
		FileInputStream fis=new FileInputStream("D:\\User\\Desktop\\testScriptdata.xlsx");
		
		//step2: Open workbook in read mode
		Workbook wb=WorkbookFactory.create(fis);
		
		//step3: get the control of the "org" sheet
		Sheet sh=wb.getSheet("org");
		
		//step4: get the control of the 1st row
		Row row=sh.getRow(1);
		
		//step5: get the control of the 2nd cell and read the string data
		Cell cel=row.getCell(2);
		String data = cel.getStringCellValue();  //to get the string data we use getStringCellValue()
		System.out.println(data);
		
		//step6: close the workbook
		wb.close();
		
	}

}
