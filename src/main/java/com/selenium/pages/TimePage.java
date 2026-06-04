package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TimePage {
	WebDriver driver;

	public TimePage(WebDriver driver) {
		this.driver = driver;
	}

	private By TimeMenu = By.xpath("//span[text()='Time']");

	public void clickTimepage() {

		driver.findElement(TimeMenu).click();
	}

}
