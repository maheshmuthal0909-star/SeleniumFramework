package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.selenium.utils.WaitUtils;

public class AddUserPage {

    WebDriver driver;

    public AddUserPage(WebDriver driver) {

        this.driver = driver;
    }

    private By usernameField =
            By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");

    private By passwordField =
            By.xpath("(//input[@type='password'])[1]");

    private By confirmPasswordField =
            By.xpath("(//input[@type='password'])[2]");

    private By saveButton =
            By.xpath("//button[@type='submit']");

    public void enterUsername(
            String username) {

        WaitUtils.waitForVisibility(
                driver,
                usernameField)
                .sendKeys(username);
    }

    public void enterPassword(
            String password) {

        WaitUtils.waitForVisibility(
                driver,
                passwordField)
                .sendKeys(password);
    }

    public void enterConfirmPassword(
            String password) {

        WaitUtils.waitForVisibility(
                driver,
                confirmPasswordField)
                .sendKeys(password);
    }

    public void clickSave() {

        WaitUtils.waitForClickability(
                driver,
                saveButton)
                .click();
    }

    public void addUser(
            String username,
            String password) {

        enterUsername(username);

        enterPassword(password);

        enterConfirmPassword(password);

        clickSave();
    }
}