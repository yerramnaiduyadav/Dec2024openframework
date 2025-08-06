package com.qa.opencart.constants;

import java.util.List;

public class Appconstants {
	public static final int DFAULT_TIMEOUT = 5;
	public static final int MEDIUM_DFAULT_TIMEOUT = 10;
	public static final int LONG_DFAULT_TIMEOUT = 15;
	
	public static final String LOGIN_PAGE_TITLE = "Account Login";
	public static final String HOME_PAGE_TITLE = "My Account";
	public static final String LOGIN_PAGE_FRACTION_URL = "route=account/login";
	public static final String HOME_PAGE_FRACTION_URL = "route=account/account";
	
	public static List<String> expectedAccPageHeaderList = List.of("My Account",
															"My Orders",
															"My Affiliate Account",
															"Newsletter");
	
	public static final String REGISTER_SUCESS_MESG = "Your Account Has Been Created";
	public static final String REGISTER_DATA_NAME = "prompt";
	public static final String PRODUCT_SHEET_NAME = "product";

	
}
