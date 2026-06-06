package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.selenium.utils.WaitUtils;

public class AddPIMPage {

	WebDriver driver;

	public AddPIMPage(WebDriver driver) {

		this.driver = driver;
	}

	private By firstName = By.xpath("//input[@name='firstName']");

	private By middleName = By.xpath("//input[@name='middleName']");

	private By lastName = By.xpath("//input[@name='lastName']");

	private By empID = By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");

	

	private By createLoginToggle = By.xpath("//span[contains(@class,'oxd-switch-input')]");

	private By userName = By.xpath("(//input[@class='oxd-input oxd-input--active'])[3]");

	private By statusCheckbox = By.xpath("(//span[contains(@class,'oxd-radio-input')])[1]");

	private By passWord = By.xpath("(//input[@type='password'])[1]");

	private By cnfPassword = By.xpath("(//input[@type='password'])[2]");

	private By saveButton = By.xpath("//button[@type='submit']");

	public void enterFirstName(String firstNameValue) {

		WaitUtils.waitForVisibility(driver, firstName).sendKeys(firstNameValue);
	}

	public void enterMiddleName(String middleNameValue) {

		WaitUtils.waitForVisibility(driver, middleName).sendKeys(middleNameValue);
	}

	public void enterLastName(String lastNameValue) {

		WaitUtils.waitForVisibility(driver, lastName).sendKeys(lastNameValue);
	}

	public void enterEmployeeId(String empIdValue) {

		WaitUtils.waitForVisibility(driver, empID).sendKeys(empIdValue);
	}

	public void enableCreateLoginDetails() {

		WaitUtils.waitForClickability(driver, createLoginToggle).click();
	}

	private By uploadPhoto = By.xpath("//button[@class='oxd-icon-button oxd-icon-button--solid-main employee-image-action']");

	public void uploadPhoto(String filePath) {

		WaitUtils.waitForVisibility(driver, uploadPhoto).sendKeys(filePath);
	}

	public void enterUsername(String username) {

		WaitUtils.waitForVisibility(driver, userName).sendKeys(username);
	}

	public void enableStatus() {

		WaitUtils.waitForClickability(driver, statusCheckbox).click();
	}

	public void enterPassword(String password) {

		WaitUtils.waitForVisibility(driver, passWord).sendKeys(password);
	}

	public void enterConfirmPassword(String confirmPassword) {

		WaitUtils.waitForVisibility(driver, cnfPassword).sendKeys(confirmPassword);
	}

	public void clickSave() {

		WaitUtils.waitForClickability(driver, saveButton).click();
	}
}