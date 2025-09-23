package datadriventesting;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.Test;

public class SeleniumTestReadDataFromRunTime {

	 
     @Test
     public void createorgtest() {
    	 
     
     
    	 //Read common data from CMD
        String URL=System.getProperty("url");
		//String BROWSER=System.getProperty("browser");
		String USERNAME=System.getProperty("username");
		String PASSWORD=System.getProperty("password");
		
    	
      
    	
    	
    	WebDriver driver=new ChromeDriver();
    	
//    	 if(BROWSER.equals("chrome")) {
//    		 driver=new ChromeDriver();
//    	 }else if(BROWSER.equals("firefox")) {
//    		 driver=new FirefoxDriver();
//    	 }else if(BROWSER.equals("edge")) {
//    		 driver=new EdgeDriver();
//    	 }else {
//    		 driver=new ChromeDriver();
//    	 }
    	driver.get(URL);
    	driver.findElement(By.id("username")).clear();
 		driver.findElement(By.id("username")).sendKeys(USERNAME);
 		driver.findElement(By.id("password")).clear();
 		driver.findElement(By.id("password")).sendKeys(PASSWORD);
 		driver.findElement(By.xpath("//button[text()='Sign in']")).click();

     }
    	 
     }
     

