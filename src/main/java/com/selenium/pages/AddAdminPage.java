package com.selenium.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.selenium.utils.WaitUtils;

public class AddAdminPage {

	WebDriver driver;

	public AddAdminPage(WebDriver driver) {

		this.driver = driver;
	}

	private By userRoleDropdown = By.xpath("(//i[@class='oxd-icon bi-caret-down-fill oxd-select-text--arrow'])[1]"); 
	private By employeeNameField = By.xpath("//input[@placeholder='Type for hints...']"); 
	private By statusDropdown = By.xpath("(//i[@class='oxd-icon bi-caret-down-fill oxd-select-text--arrow'])[2]");
	private By usernameField = By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");
	private By passwordField = By.xpath("//label[text()='Password']/following::input[1]"); 
	private By confirmPasswordField = By.xpath("//label[text()='Confirm Password']/following::input[1]");
	private By saveButton = By.xpath("//button[@type='submit']");
	
	
	
	

	public void selectUserRole(String role) {

	    WebElement dropdown = driver.findElement(userRoleDropdown);

	    Actions action = new Actions(driver);
	    action.moveToElement(dropdown).click().perform();

	    By option = By.xpath("//div[@role='option']//span[text()='" + role + "']");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(option));

	    driver.findElement(option).click();
	}

	public void enterEmployeeName(String employeeName) {

		WaitUtils.waitForVisibility(driver, employeeNameField).sendKeys(employeeName);
	}

	public void selectStatus(String status) {

		WaitUtils.waitForClickability(driver, statusDropdown).click();

		WaitUtils.waitForSeconds(2);

		WebElement statusValue = driver.findElement(By.xpath("//span[normalize-space()='" + status + "']"));

		Actions actions = new Actions(driver);

		actions.moveToElement(statusValue).click().perform();
	}

	public void enterUsername(String username) {

		WaitUtils.waitForVisibility(driver, usernameField).sendKeys(username);
	}

	public void enterPassword(String password) {

		WaitUtils.waitForVisibility(driver, passwordField).sendKeys(password);
	}

	public void enterConfirmPassword(String password) {

		WaitUtils.waitForVisibility(driver, confirmPasswordField).sendKeys(password);
	}

	public void clickSave() {

		WaitUtils.waitForClickability(driver, saveButton).click();
	}
}