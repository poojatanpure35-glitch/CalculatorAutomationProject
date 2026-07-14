package com.calculator.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.calculator.base.BaseClass;
import com.calculator.pages.HomePage;

//HomePageTest हा BaseClass ला inherit करतो.
//त्यामुळे BaseClass मधील driver, setup() आणि tearDown()
//पुन्हा लिहावे लागत नाहीत.
public class HomePageTest extends BaseClass 
{
     @Test
     public void verifyHomePageTitle()
     // हा method Homepage चा Title verify करतो.
	 {
	        // Browser मध्ये open असलेल्या page चा actual title घेतो.
              String actualTitle=driver.getTitle();
              String expectedTitle="Calculator.net: Free Online Calculators - Math, Fitness, Finance, Science";
	 
              Assert.assertEquals(actualTitle, expectedTitle);
              // Actual Title आणि Expected Title compare करतो.
              // दोन्ही सारखे असतील तर Test PASS.
              // वेगळे असतील तर Test FAIL.
              System.out.println("Home Page Title Verified Successfully");
              // Test pass झाल्यावर Console मध्ये हा message print होईल.
              
	 }
     @Test
     public void verifyBMICalculatorNavigation() {

         // HomePage class चा object तयार केला.
         HomePage home = new HomePage(driver);

         // BMI Calculator link वर click करतो.
         home.clickBMICalculator();
     }
	}


