package com.calculator.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.calculator.base.BaseClass;
import com.calculator.pages.BMIPage;
import com.calculator.pages.HomePage;

public class BMIPageTest extends BaseClass
{
	 @Test
	    public void verifyUSUnitsBMICalculation() 
	    {
		 HomePage home = new HomePage(driver);
		 home.clickBMICalculator();
		 BMIPage bmi = new BMIPage(driver);
		 bmi.enterAge("23");
		 bmi.selectFemale();
		 bmi.enterHeightFeet("5");
		 bmi.enterHeightInches("4");
		 bmi.enterWeight("160");
		 bmi.clickCalculate();
		 String result = bmi.getBMIResult();

		    System.out.println("BMI Result: " + result);

		    Assert.assertTrue(result.contains("27.5"));

	    }
	 @Test
	 public void verifyMetricUnitsBMICalculation() {

	     HomePage home = new HomePage(driver);
	     home.clickBMICalculator();

	     BMIPage bmi = new BMIPage(driver);

	     bmi.clickMetricTab();

	     bmi.enterAge("23");
	     bmi.selectFemale();
	     bmi.enterHeightCm("165");
	     bmi.enterWeightKg("65");

	     bmi.clickCalculate();

	     String result = bmi.getBMIResult();

	     System.out.println(result);

	     Assert.assertTrue(result.contains("23"));
	 }
	 
		}


