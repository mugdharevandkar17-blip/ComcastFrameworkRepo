package datadriventesting;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadMultipleDataFromExcelTest {

	public static void main(String[] args) throws Throwable {
		
        FileInputStream fis=new FileInputStream("D:\\User\\Desktop\\testScriptdata.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("Sheet2");
		//Row row = sh.getRow(1);
		
		//if i want to read one data
		
//		String column1Data = row.getCell(0).toString();
//		String column2Data = row.getCell(1).toString();
//		System.out.println(column1Data+" "+column2Data);
		
		//if i want multiple data
		for(int i=1;i<60;i++) {
			Row row1 = sh.getRow(i);
			String column1Data = row1.getCell(0).toString();
			String column2Data = row1.getCell(1).toString();
			System.out.println(column1Data+" "+column2Data);
			
		}
		wb.close();

	}

}
