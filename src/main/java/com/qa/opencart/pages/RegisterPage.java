package com.qa.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.opencart.constants.Appconstants;
import com.qa.opencart.utils.ElementUtil;
import com.qa.opencart.utils.StringUtils;

public class RegisterPage {
	private WebDriver driver;
	private ElementUtil eleutil;
	
	private final By firstName = By.id("input-firstname");
	private final By lastName =  By.id("input-lastname");
	private final By email  = By.id("input-email");
	private final By telephone = By.id("input-telephone");
	private final By password = By.id("input-password");
	private final By confirmPassword = By.id("input-confirm");
	
	private final By subscribeYes = By.xpath("(//label[@class='radio-inline'])[position()=1]/input[@type='radio']");
	private final By subscribeNO = By.xpath("(//label[@class='radio-inline'])[position()=2]/input[@type='radio']");
	private final By agreeCheckBox = By.name("agree");
	private final By continueButton = By.xpath("//input[@type='submit' and @value ='Continue']");

	private final By registerLink = By.linkText("Register");
	private final By logoutLink = By.linkText("Logout");
	private final By sucessMesg =By.cssSelector("div#content h1");
	
	
	
	
	
	public RegisterPage(WebDriver driver) {
		this.driver=driver;
		eleutil = new ElementUtil(driver);
	}	
	public boolean userRegistraion(String firstName,String lastName,
			String telephone, String password, String subscribe) {
		
		eleutil.waitForElementVisible(this.firstName,Appconstants.DFAULT_TIMEOUT).sendKeys(firstName);
		eleutil.doSendKeys(this.lastName, lastName);
		eleutil.doSendKeys(this.email, StringUtils.getRandomEmailId());
		eleutil.doSendKeys(this.telephone, telephone);
		eleutil.doSendKeys(this.password, password);
		eleutil.doSendKeys(confirmPassword, password);
		if(subscribe.equalsIgnoreCase("yes")) {
			eleutil.doClick(subscribeYes);
		}
		else {
			eleutil.doClick(subscribeNO);
		}
		
		eleutil.doClick(agreeCheckBox);
		eleutil.doClick(continueButton);
		
		if(eleutil.waitForElementVisible(sucessMesg, Appconstants.MEDIUM_DFAULT_TIMEOUT).getText().contains(Appconstants.REGISTER_SUCESS_MESG)){
			eleutil.doClick(logoutLink);
			eleutil.doClick(registerLink);
			
			return true;
		}
		return false;
		
	}
	
}	

