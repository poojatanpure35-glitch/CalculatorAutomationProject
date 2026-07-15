package com.calculator.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BMIPage
{
    // WebDriver object

	WebDriver driver;
	public BMIPage(WebDriver driver) 
	{
	    // Constructor
	    this.driver = driver;
	}
	 // BaseClass मधून आलेला driver या class मध्ये store करतो.
    // ===================== Locators =====================

	    By age = By.name("cage");
	    By femaleRadio = By.id("csex2");
	    By heightFeet = By.id("cheightfeet");
	    By heightInches = By.id("cheightinch");
	    By weight = By.id("cpound");
	    By calculateButton = By.xpath("//input[@value='Calculate']");
	    By bmiResult = By.className("bigtext");
	    
	 // Metric Units
	    By metricTab = By.linkText("Metric Units");
	    By heightCm = By.id("cheightmeter");
	    By weightKg = By.id("ckg");
	    
	    // ===================== Methods =====================

	    // Age enter करतो
	    public void enterAge(String ageValue) {
	        driver.findElement(age).clear();
	        driver.findElement(age).sendKeys(ageValue);
	    }

	    // Female select करतो
	    public void selectFemale() 
	    {

	    	 driver.findElement(By.xpath("//span[@class='rbmark']")).click();	    }

	    // Height (Feet)
	    public void enterHeightFeet(String feet) {
	        driver.findElement(heightFeet).clear();
	        driver.findElement(heightFeet).sendKeys(feet);
	    }

	    // Height (Inches)
	    public void enterHeightInches(String inch) {
	        driver.findElement(heightInches).clear();
	        driver.findElement(heightInches).sendKeys(inch);
	    }

	    // Weight
	    public void enterWeight(String wt) {
	        driver.findElement(weight).clear();
	        driver.findElement(weight).sendKeys(wt);
	    }

	    // Calculate button
	    public void clickCalculate() {
	        driver.findElement(calculateButton).click();
	    }
	    public String getBMIResult() {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(driver -> driver.findElement(bmiResult).isDisplayed());
	        return driver.findElement(bmiResult).getText();
	    }
	    public void clickMetricTab() {
	        driver.findElement(metricTab).click();
	    }

	    public void enterHeightCm(String cm) {
	        driver.findElement(heightCm).clear();
	        driver.findElement(heightCm).sendKeys(cm);
	    }

	    public void enterWeightKg(String kg) {
	        driver.findElement(weightKg).clear();
	        driver.findElement(weightKg).sendKeys(kg);
	    }
	
	
}

