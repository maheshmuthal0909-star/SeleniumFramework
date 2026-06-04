package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ForgotPasswordPage {
	WebDriver driver;
	  public ForgotPasswordPage(WebDriver driver) {
	        this.driver = driver;
	    }
	  private By forgotpasswordlink =
	            By.xpath("//p[@class='oxd-text oxd-text--p orangehrm-login-forgot-header']");
	  
	  private By forgotpasswordusername =
	            By.xpath("//input[@class='oxd-input oxd-input--active']");
	  
	  private By resetpasswordbutton =
	            By.xpath("//button[@type='submit']");
	  
	  
	  public void clickForgotPassword() {

	        driver.findElement(
	        		forgotpasswordlink).click();
	    }
	  public void enterUsername(
	            String user) {

	        driver.findElement(
	        		forgotpasswordusername).sendKeys(user);
	    }
	  public void clickResetPassword() {

	        driver.findElement(
	        		resetpasswordbutton).click();
	    }
}

