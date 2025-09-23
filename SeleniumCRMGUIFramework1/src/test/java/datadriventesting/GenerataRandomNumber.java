package datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class GenerataRandomNumber {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		//generate randon number
		Random rm=new Random();
		int rmint = rm.nextInt(1000);
		
		//read the data from excel file
		FileInputStream fis=new FileInputStream("D:\\User\\Desktop\\ExcelFile\\testScriptdata.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("org");
		Row row = sh.getRow(1);
		String orgname = row.getCell(2).toString()+rmint;
		wb.close();

	}

}
