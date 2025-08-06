package com.qa.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static com.qa.opencart.constants.Appconstants.*; 

import com.qa.opencart.utils.ElementUtil;

public class LoginPage {
	private WebDriver driver;
	private ElementUtil eleutil;
	//private By locators
	private final By eamil = By.id("input-email");
	private final By password = By.id("input-password");
	private final By loginbutton = By.xpath("//input[@value='Login']");
	private final By forgottpwdlink = By.linkText("Forgotten Password");
	private final By registerlink = By.linkText("Register");
	
	//public page constructor
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		eleutil = new ElementUtil(driver);
	}
	
	//public page actions/methods
	
	public String getLoginPageTitle() {
		String title = eleutil.waitFotTitleIs(LOGIN_PAGE_TITLE,DFAULT_TIMEOUT); 
		
		System.out.println("LoginPage titl is " + title); 
		return title;	
	}
	
	public String getLoginPageUrl() {
		
		String url = eleutil.waitForURLContains(LOGIN_PAGE_FRACTION_URL, DFAULT_TIMEOUT);
		System.out.println("LoginPage url is " + url);
		return url;
	}
	
	public boolean isForgotpwdlinkexist() {
	return	eleutil.isElementDisplayed(forgottpwdlink);
	}
	
	public AccountsPage doLogin(String username, String pwd) {
		System.out.println("user credentials :" +username+ ":"+pwd);
		eleutil.waitForElementVisible(eamil, MEDIUM_DFAULT_TIMEOUT).sendKeys(username);
		
		eleutil.doSendKeys(password, pwd);
		eleutil.doClick(loginbutton);
		
		
	return new AccountsPage(driver);
	}
	
	public RegisterPage navugateToRegister() {
		eleutil.clickWhenReady(registerlink, DFAULT_TIMEOUT);
		return new RegisterPage(driver);
	
	
	}
	
	
}
