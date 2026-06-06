package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.selenium.utils.WaitUtils;

public class DashboardPage {

	WebDriver driver;

	public DashboardPage(WebDriver driver) {

		this.driver = driver;
	}

	private By adminMenu = By.xpath("//span[text()='Admin']");

	private By pimMenu = By.xpath("//span[text()='PIM']");

	private By leaveMenu = By.xpath("//span[text()='Leave']");

	private By timeMenu = By.xpath("//span[text()='Time']");
	
	private By recruitmentmenu = By.xpath("//span[text()='Recruitment']");

	public void clickAdmin() {

		WaitUtils.waitForClickability(driver, adminMenu).click();
	}

	public void clickPIM() {

		WaitUtils.waitForClickability(driver, pimMenu).click();
	}

	public void clickLeave() {

		WaitUtils.waitForClickability(driver, leaveMenu).click();
	}

	public void clickTime() {

		WaitUtils.waitForClickability(driver, timeMenu).click();
	}
	
	public void clickRecruitment() {

		WaitUtils.waitForClickability(driver, recruitmentmenu).click();
	}
}