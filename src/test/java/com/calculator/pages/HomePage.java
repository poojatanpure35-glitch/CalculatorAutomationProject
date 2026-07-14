package com.calculator.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

	    // WebDriver object declare केला.
	    WebDriver driver;

	    // Constructor तयार केला.
	    // BaseClass मधून आलेला driver या class मध्ये store करतो.
	    public HomePage(WebDriver driver) {

	        this.driver = driver;
	    }

	    // BMI Calculator link locator
	    By bmiCalculator = By.linkText("BMI Calculator");

	    // BMI Calculator वर click करण्यासाठी method
	    public void clickBMICalculator() {

	        driver.findElement(bmiCalculator).click();
	        
	    }

	}


