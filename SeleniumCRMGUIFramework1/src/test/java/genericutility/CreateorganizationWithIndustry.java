package genericutility;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class CreateorganizationWithIndustry {

	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("D:\\User\\Desktop\\ExcelFile\\commondata1.properties");
		Properties prop=new Properties();
		prop.load(fis);
		
		String BROWSER=prop.getProperty("browser");
		String URL=prop.getProperty("url");
		String USERNAME=prop.getProperty("username");
		String PASSWORD=prop.getProperty("password");
		
		FileInputStream fis1=new FileInputStream("D:\\User\\Desktop\\ExcelFile\\DataBook2.xlsx");
		Workbook wb=WorkbookFactory.create(fis1);
		Sheet sh=wb.getSheet("Sheet1");
		Row row=sh.getRow(4);
		String orgName = row.getCell(2).toString();
		String industry = row.getCell(3).toString();
		String type = row.getCell(4).toString();
		wb.close();
		WebDriver driver=null;
		if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
		}
		else if(BROWSER.equals("firefox")) {
			driver=new FirefoxDriver();
		}
		else if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}
		else {
			driver=new ChromeDriver();
		}
		if (driver != null) {
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		}
		driver.get(URL);
		//Navigate to organization module
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		
		//Navigate to organization module
		driver.findElement(By.linkText("Organizations")).click();
		
		//Click on "Create organization" Button
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		
		driver.findElement(By.name("accountname")).sendKeys(orgName);
		
		//select value from Dropdown
		WebElement sell1 = driver.findElement(By.name("industry"));
		Select sc=new Select(sell1);
		sc.selectByVisibleText(industry);
		
		 WebElement sell2 = driver.findElement(By.name("accounttype"));
		 Select sc1=new Select(sell2);
		sc1.selectByVisibleText(type);
		driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
		
		String actIndustry = driver.findElement(By.id("dtlview_Industry")).getText();
		if(actIndustry.equals(industry)) {
			System.out.println(industry+"information is verified===>PASS");
			}
			else {
				System.out.println(industry+"information is not verfied===>FAIL");
			}
		
		
		String actType = driver.findElement(By.id("dtlview_Type")).getText();

		if(actType.equals(type)) {
			System.out.println(type+"information is verified===>PASS");
			}
			else {
				System.out.println(type+"information is not verfied===>FAIL");
			}
		driver.quit();


	}

}
