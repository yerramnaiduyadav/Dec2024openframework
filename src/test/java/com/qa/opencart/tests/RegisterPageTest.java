package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.Appconstants;
import com.qa.opencart.utils.ExcelUtil;

public class RegisterPageTest extends BaseTest {
	
	@BeforeClass
	public void registerSetup() {
		registerPage = Loginpage.navugateToRegister();
	}
	
	@DataProvider
	public Object[][] getUserTestData() {
		return new Object[][] {
			{"bindu","meata",  "9120422821", "vishal@123", "yes"},
			{"prabha", "bulbu",  "9120426822", "rahul@123", "yes"},
			{"bappam", "kittigadu", "9199124823", "sairam@123", "yes"}
			
			};
	}
	
	@DataProvider
	public Object[][] getUserRegData() {
		Object regData[][] = ExcelUtil.getTestData(Appconstants.REGISTER_DATA_NAME);
		
		return regData;
		
	}
	
	
	@Test(dataProvider = "getUserRegData")
	public void userRegisterTest(String firstName,String lastName,
			String telephone, String password, String subscribe) {
	Assert.assertTrue(registerPage.userRegistraion(firstName, 
			lastName, telephone,password , subscribe));
	
	
		
		
	}
	
	
}
