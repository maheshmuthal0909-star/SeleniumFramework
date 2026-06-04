package com.selenium.pages;
//package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class PIMPage {
	
	   WebDriver driver;
	   public PIMPage(WebDriver driver) {

	        this.driver = driver;
	    }
	   private By addEmployeeButton =
	            By.xpath("//a[text()='Add Employee']");
	   public void clickAddEmployee() {

	        driver.findElement(
	                addEmployeeButton).click();
	    }

}
