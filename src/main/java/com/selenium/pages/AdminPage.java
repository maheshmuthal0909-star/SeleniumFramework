package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminPage {

    WebDriver driver;

    public AdminPage(WebDriver driver) {

        this.driver = driver;
    }

    private By adminMenu =
            By.xpath("//span[text()='Admin']");

    private By usernameField =
            By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");

    private By searchButton =
            By.xpath("//button[@type='submit']");

    private By addButton =
            By.xpath("//button[contains(.,'Add')]");

    public void clickAdmin() {

        driver.findElement(
                adminMenu).click();
    }

    public void enterUsername(
            String username) {

        driver.findElement(
                usernameField).clear();

        driver.findElement(
                usernameField).sendKeys(
                        username);
    }

    public void clickSearch() {

        driver.findElement(
                searchButton).click();
    }

    public void clickAddButton() {

        driver.findElement(
                addButton).click();
    }

    public void searchUser(
            String username) {

        enterUsername(username);

        clickSearch();
    }
}