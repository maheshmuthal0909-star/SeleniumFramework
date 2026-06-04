package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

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

        WebElement user =
                driver.findElement(usernameField);

        WaitUtils.waitForVisibility(
                driver,
                user);

        user.sendKeys(username);
    }

    public void enterPassword(
            String password) {

        WebElement pass =
                driver.findElement(passwordField);

        WaitUtils.waitForVisibility(
                driver,
                pass);

        pass.sendKeys(password);
    }

    public void enterConfirmPassword(
            String password) {

        WebElement confirm =
                driver.findElement(confirmPasswordField);

        WaitUtils.waitForVisibility(
                driver,
                confirm);

        confirm.sendKeys(password);
    }

    public void clickSave() {

        WebElement save =
                driver.findElement(saveButton);

        WaitUtils.waitForClickability(
                driver,
                save);

        save.click();
    }
}