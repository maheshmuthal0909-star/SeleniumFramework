package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.selenium.utils.WaitUtils;

public class PIMPage {

    WebDriver driver;

    public PIMPage(WebDriver driver) {

        this.driver = driver;
    }

    private By pimMenu =
            By.xpath("//span[text()='PIM']");

    private By addEmployeeButton =
            By.xpath("//a[text()='Add Employee']");

    public void clickPIM() {

        WaitUtils.waitForClickability(
                driver,
                pimMenu)
                .click();
    }

    public void clickAddEmployee() {

        WaitUtils.waitForClickability(
                driver,
                addEmployeeButton)
                .click();
    }
}