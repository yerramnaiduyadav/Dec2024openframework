package com.qa.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.opencart.constants.Appconstants;
import com.qa.opencart.utils.ElementUtil;

public class SearchResultsPage {
	private WebDriver driver;
	private ElementUtil eleutil;
	
	private final By resultsProduct = By.cssSelector("div.product-thumb"); 
	
	public SearchResultsPage(WebDriver driver) {
		this.driver = driver;
	eleutil = new ElementUtil(driver);
	}
	
	public int getResultsProductCount() {
		
		int searchCount = eleutil.waitForAllElementsVisible(resultsProduct, Appconstants.MEDIUM_DFAULT_TIMEOUT).size();
		System.out.println("total number of products is : " + searchCount);
		return searchCount;
	}
	
	public ProductInfoPage selectProduct(String productname) {
		System.out.println("product name is " + productname);
		eleutil.doClick(By.linkText(productname));
		
		return new ProductInfoPage(driver);
		
	}
	

}
