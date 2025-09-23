package Scenarios;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class FetchAmazonDatausingPropertyFile {

	public static void main(String[] args) throws IOException, InterruptedException {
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
		Thread.sleep(3000);		
		driver.quit();	
		
	}

}
