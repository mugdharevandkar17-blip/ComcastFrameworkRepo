package Scenarios;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class AmzonDataBackToExcel {

	public static void main(String[] args) throws Exception {
		FileInputStream fis=new FileInputStream("D:\\User\\Desktop\\ExcelFile\\commondata4.properties");
		Properties obj=new Properties();
		obj.load(fis);
			
		String BROWSER = obj.getProperty("browser");
		String URL = obj.getProperty("url");
		
		WebDriver driver=null;
		if(BROWSER.equals("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(BROWSER.equals("firefox"))
		{
			driver=new FirefoxDriver();
		}
		else if(BROWSER.equals("edge"))
		{
			driver=new EdgeDriver();
		}
		else {
			System.out.println("Invalid browser name in property file");
		}
		if (driver != null) {
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		}

		driver.get(URL);
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("mobile"+Keys.ENTER);
		driver.findElement(By.xpath("//div[@class='a-section']//div[@class='a-section a-spacing-none a-spacing-top-mini']//span[@id='a-autoid-1']//button[text()='Add to cart']")).click();
		driver.findElement(By.id("nav-cart-count-container")).click();
		driver.findElement(By.xpath("//button[@aria-label='Increase quantity by one']")).click();
		String price = driver.findElement(By.xpath("//span[@class='a-price a-text-price sc-product-price sc-white-space-nowrap a-size-medium']")).getText();
		System.out.println(price);
		price=price.replaceAll("[^0-9]", "");
		int ProductPricce = Integer.parseInt(price);
		
		FileInputStream fis1=new FileInputStream("D:\\User\\Desktop\\ExcelFile\\AmzonData.xlsx");
		Workbook wb=WorkbookFactory.create(fis1);
		Sheet sh=wb.getSheet("Sheet1"); 
		Row row = sh.getRow(1);
		Cell cell = row.createCell(3);
		cell.setCellType(CellType.NUMERIC);
		cell.setCellValue(ProductPricce);
		
		FileOutputStream fos=new FileOutputStream("D:\\User\\Desktop\\ExcelFile\\AmzonData.xlsx");
		wb.write(fos);
		wb.close();
		System.out.println("=====");
		
		
	}
 
}
