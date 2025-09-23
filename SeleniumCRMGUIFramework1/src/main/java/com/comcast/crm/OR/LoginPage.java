package com.comcast.crm.OR;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

public class LoginPage {
	
	WebDriverUtility wb=new WebDriverUtility();
	//creating constructor
   WebDriver driver;
 	public LoginPage(WebDriver driver) {
 		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//Rule2 :  Object creation
	//Rule3 :  Object initialization
	@FindBy(name="user_name")
	private WebElement usernameEdt;
	
	@FindBy(name="user_password")
	private WebElement passwordEdt;
	
	@FindBy(id="submitButton")
	private WebElement loginbtn;

	
	//Rule4 :  Object Encapulation
	public WebElement getUsernameEdt() {
		return usernameEdt;
	}

	public WebElement getPasswordEdt() {
		return passwordEdt;
	}

	public WebElement getLoginbtn() {
		return loginbtn;
	}
	/**
	 * login to application based o username,password,url
	 * @param url
	 * @param username
	 * @param password
	 */
	//second way
	public void LoginToapp(String url,String username,String password) {
		wb.waitForPageToLoad(driver);
		driver.get(url);
		usernameEdt.sendKeys(username);
		passwordEdt.sendKeys(password);
		loginbtn.click();
		
	}
	
	


}
