package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.selenium.utils.WaitUtils;

public class AdminPage {

	WebDriver driver;

	public AdminPage(WebDriver driver) {

		this.driver = driver;
	}

	private By adminMenu = By.xpath("//span[text()='Admin']");

	private By usernameField = By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");

	private By searchButton = By.xpath("//button[@type='submit']");

	private By addButton = By.xpath("//button[contains(.,'Add')]");

	public void clickAdmin() {

		WaitUtils.waitForClickability(driver, adminMenu).click();
	}

	public void enterUsername(String username) {

		WaitUtils.waitForVisibility(driver, usernameField).clear();

		WaitUtils.waitForVisibility(driver, usernameField).sendKeys(username);
	}

	public void clickSearch() {

		WaitUtils.waitForClickability(driver, searchButton).click();
	}

	public void clickAddButton() {

		WaitUtils.clickUsingActions(driver, addButton);
	}

	public void searchUser(String username) {

		enterUsername(username);

		clickSearch();
	}
}