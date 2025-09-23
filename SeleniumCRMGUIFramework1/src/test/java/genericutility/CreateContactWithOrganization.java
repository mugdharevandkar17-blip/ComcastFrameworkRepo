package genericutility;

import java.io.FileInputStream;

import java.time.Duration;
import java.util.Properties;
import java.util.Set;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CreateContactWithOrganization {

	public static void main(String[] args) throws Throwable  {
		FileInputStream fis=new FileInputStream("D:\\User\\Desktop\\ExcelFile\\commondata1.properties");
		Properties prop=new Properties();
		prop.load(fis);
		
		String BROWSER=prop.getProperty("browser");
		String URL=prop.getProperty("url");
		String USERNAME=prop.getProperty("username");
		String PASSWORD=prop.getProperty("password");
		
		FileInputStream fis1=new FileInputStream("D:\\User\\Desktop\\ExcelFile\\DataBook2.xlsx");
		Workbook wb=WorkbookFactory.create(fis1);
		Sheet sh=wb.getSheet("contact");
		Row row=sh.getRow(7);
		String orgName = row.getCell(2).toString();
		String contact1 = row.getCell(3).toString();
		String phNo = row.getCell(5).toString();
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
		
		//Enter all the details & create new organization
		driver.findElement(By.name("accountname")).sendKeys(orgName);
		driver.findElement(By.name("phone")).sendKeys(phNo);		
		driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
		
		//verify phono
		String actphNo = driver.findElement(By.id("dtlview_Phone")).getText();
		if(actphNo.trim().equals(phNo)) {
			System.out.println(actphNo+" Phone NO Is Verified ");
		}
		else {
			System.out.println(actphNo+" Phone NO Is not Verified ");
			
		}
		 
		
		driver.findElement(By.linkText("Contacts")).click();
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
		
		driver.findElement(By.name("lastname")).sendKeys(contact1);
		driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();
		
		//Switch To Child Window
		Set<String> set = driver.getWindowHandles();
		for(String windowID:set) {
			driver.switchTo().window(windowID);
			@Nullable
			String url1 = driver.getCurrentUrl();
			if(url1.contains("module=Accounts")) {
				break;
			}
		}
		
		driver.findElement(By.name("search_text")).sendKeys(orgName);
		driver.findElement(By.name("search")).click();
		
		//we have to create dynamic xpath
		driver.findElement(By.xpath("//a[text()='"+orgName+"']")).click();
		Set<String> set1 = driver.getWindowHandles();
		for(String windowID:set1) {
			driver.switchTo().window(windowID);
			@Nullable
			String url1 = driver.getCurrentUrl();
			if(url1.contains("Contacts&action")) {
				break;
			}
		}
		
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();	
		
		//verify Header msg Expected Result
		String headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if(headerInfo.contains(contact1)) {
			System.out.println(contact1+"is created===>PASS");
			}
			else {
				System.out.println(contact1+"is not created===>FAIL");
			}
		 
		//Verify header orgName into Expected Result
		String actOrgName = driver.findElement(By.id("mouseArea_Organization Name")).getText();
		if(actOrgName.trim().equals(orgName)) {
			System.out.println(orgName+"information is created===>PASS");
			}
			else {
				System.out.println(orgName+"information is not created===>FAIL");
			}
		
		driver.quit();
	 
	

		
		
		
		
		
	}

}
