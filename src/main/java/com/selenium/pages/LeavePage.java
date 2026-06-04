package com.selenium.pages;
//package com.selenium.pages;
//package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class LeavePage {
	WebDriver driver;
	   public LeavePage(WebDriver driver) {

	        this.driver = driver;
	    }
	   
	   private By leavepage =
		        By.xpath("//a[@class='oxd-main-menu-item active']");

	   public void clickleavepage() {

	        driver.findElement(
	        		leavepage).click();
	    }}

