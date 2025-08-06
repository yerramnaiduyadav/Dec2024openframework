package com.qa.opencart.pages;

import static com.qa.opencart.constants.Appconstants.*;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qa.opencart.factory.DriverFactory;
import com.qa.opencart.utils.ElementUtil;

public class AccountsPage {
	private WebDriver driver;
	private ElementUtil eleutil;
	private final By headrs = By.cssSelector("div#content> h2");
	private final By search = By.name("search");
	private final By searchIcon = By.cssSelector("div#search button");
	
	private static Logger log = LogManager.getLogger(AccountsPage.class);
	
	public AccountsPage(WebDriver driver) {
		this.driver = driver;
	eleutil = new ElementUtil(driver);
	}

	public String getAccPageTitle() {
		
		String title = eleutil.waitFotTitleIs(HOME_PAGE_TITLE,DFAULT_TIMEOUT); 
		//System.out.println("Home Page titl is " + title); 
		log.info("Home Page titl is " + title);
		return title;	

		}
public String getAccPageURL() {
		
		String url = eleutil.waitForURLContains(HOME_PAGE_FRACTION_URL,DFAULT_TIMEOUT); 
		System.out.println("Home Page url is " + url); 
		return url;	

		}

	public List<String> getAccPageHeaders() {
		List<WebElement> headersList = eleutil.getElements(headrs);
		List<String> headersValList = new ArrayList<String>();
		
		for(WebElement e: headersList) {
			String text=e.getText();
			headersValList.add(text);
		}
		
		System.out.println("AccountsPage headersList is : " + headersValList); 
		return headersValList;
	}
	
	public SearchResultsPage doSearchI(String SearchKey) {
		System.out.println("search key is " + SearchKey );
		eleutil.doSendKeys(search, SearchKey);
		eleutil.doClick(searchIcon);
		
		return new SearchResultsPage(driver);
		
	}
	
	
}
