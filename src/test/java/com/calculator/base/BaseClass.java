package com.calculator.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

		 // WebDriver object declare केला.
	    // हा object पूर्ण class मध्ये वापरता येईल.
	    public WebDriver driver;
	    
	     @BeforeMethod
	    public void setup()
	    {
	    	// ChromeDriver setup करतो.
	        WebDriverManager.chromedriver().setup();

	        // नवीन Chrome browser launch करतो.
	        driver = new ChromeDriver();

	        // Browser maximize करतो.
	        driver.manage().window().maximize();

	        // Calculator.net website open करतो.
	        driver.get("https://www.calculator.net");
	    }
	     @AfterMethod
	     public void tearDown() {

	         //driver.quit();
	     }
	
}
