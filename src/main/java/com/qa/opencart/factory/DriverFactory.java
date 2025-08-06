package com.qa.opencart.factory;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.opencart.exceptions.BrowserException;
import com.qa.opencart.exceptions.FrameWorkException;

 

   public class DriverFactory {
	WebDriver driver;
	Properties prop;
	OptionsManager optionsmanager;
	public static String highlight;
	
	private static Logger log = LogManager.getLogger(DriverFactory.class);
	
	public static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<WebDriver>();
	
	
	/*This method is used to intialise driver on the basis of given browsername
	 * @para browser name
	 */
	
	public WebDriver  initDriver(Properties prop)   {
		
		log.info("properties" +prop);
		String browserName = prop.getProperty("browser");
		//System.out.println("browser name is "+browserName);
		log.info("browser name is " +browserName); 
		ChainTestListener.log("browser nam " +browserName);
		
		optionsmanager = new OptionsManager(prop);
		highlight =  prop.getProperty("highlight");
		
		
		switch (browserName.toLowerCase().trim()) {
		case "chrome":
	    tlDriver.set(new ChromeDriver(optionsmanager.getChromOptions()));
			break;
			
		case "safari":
			tlDriver.set(new SafariDriver());
			break;	
		
		case "firefox":
			tlDriver.set(new FirefoxDriver(optionsmanager.getFirefoxOptions()));
			break;
		
		case "edge":
			tlDriver.set(new EdgeDriver(optionsmanager.getEdgeOptions()));
			break;	
		
			
		default:
			//System.out.println("please pass the valid browser "+browserName);
			
			log.error("plese pass crct browser " +browserName);
			throw new BrowserException("===invalid Browser===");
		
		}
		
		getDriver().get(prop.getProperty("url"));
		getDriver().manage().window().maximize();
		getDriver().manage().deleteAllCookies();
		return driver; 
	}
	
	
	/*
	 * getDriver: get local thread of the driver 
	 */
	public static WebDriver getDriver() {
		return tlDriver.get();
	}
	
	
	
	
	/**
	 * this is used to im=nitialise the proprties
	 * @return
	 */
	
		//mvn clean install -Denv="qa"
		public Properties initProp() {
		String envName = System.getProperty("env");
		
		FileInputStream ip = null;
		prop = new Properties();
		
		try {
		
		if(envName == null) {
//			System.out.println("env is null, hence tests r running in qa env");
			log.warn("env is null, hence tests r running in qa env");
			ip = new FileInputStream("./src/test/resource/config/qa.config.properties");
		}
		else {
			//System.out.println("running tests on env " +envName);
			log.info("running tests on env " +envName);
			switch (envName.toLowerCase().trim()) {
			case "qa":
				ip = new FileInputStream("./src/test/resource/config/qa.config.properties");
				break;

			case "stage":
				ip = new FileInputStream("./src/test/resource/config/stage.config.properties");
				break;
			case "dev":
			ip = new FileInputStream("./src/test/resource/config/dev.config.properties");
				break;
			case "uit":
				ip = new FileInputStream("./src/test/resource/config/uit.config.properties");
				break;
			case "prod":
				ip = new FileInputStream("./src/test/resource/config/prod.config.properties");
				break;
		

			default:
				log.error("plz pass valid nv name" +envName);
				throw new FrameWorkException("===invallid nv nam===" +envName);
				
			}
		}
		}
		catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		try {
			prop.load(ip);
		} catch (IOException e) {
			e.printStackTrace();
		}
			
		return prop;
		}
		
		
		
		public static File getScreenshotFile(){
						
			File srcFile = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);// temp dir
			return srcFile;
		}

		public static byte[] getScreenshotByte() {
			return ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.BYTES);// temp dir

		}

		public static String getScreenshotBase64() {
			return ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.BASE64);// temp dir

		}
		
		
		
	
}
