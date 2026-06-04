package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {

    WebDriver driver;

    public DashboardPage(WebDriver driver) {

        this.driver = driver;
    }

    private By adminMenu = By.xpath("//span[text()='Admin']");
    private By pimMenu =   By.xpath("//span[text()='PIM']");
    private By leaveMenu = By.xpath("//span[text()='Leave']");  
    private By TimeMenu = By.xpath("//span[text()='Time']");
    
    
    public void clickAdmin() {

        driver.findElement(adminMenu).click();
    }

    public void clickPIM() {

        driver.findElement(pimMenu).click();
    }
    
    public void clickLeave() {

        driver.findElement(leaveMenu).click();
    }
    
    public void clickTime() {

        driver.findElement(TimeMenu).click();
    }
}