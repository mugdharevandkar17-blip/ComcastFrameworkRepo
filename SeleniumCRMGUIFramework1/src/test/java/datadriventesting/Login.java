package datadriventesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {

	public static void main(String[] args) throws IOException   {
		
FileInputStream file=new FileInputStream("D:\\User\\Desktop\\commondata1.properties");
		
		// step2 : using properties class , load  all the keys 
		Properties obj=new Properties(); 
		obj.load(file);
		
		//step3 : get the  value based on key
		
		
		String BROWSER=obj.getProperty("browser");
		String URL=obj.getProperty("url");
		String USERNAME=obj.getProperty("username");
		String PASSWORD=obj.getProperty("password");
		System.out.println(BROWSER);
		System.out.println(PASSWORD);
		
	
		
		
		
		WebDriver driver=new ChromeDriver();
		driver.get(URL);
		
		driver.findElement(By.id("username")).clear();
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("password")).clear();
		driver.findElement(By.id("password")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[text()='Sign in']")).click();

}
}