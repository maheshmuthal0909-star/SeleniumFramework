package com.selenium.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.selenium.factory.DriverFactory;

public class BaseTest {

    private static ThreadLocal<WebDriver> driver =
            new ThreadLocal<>();

    public static WebDriver getDriver() {

        return driver.get();
    }

    public static void setDriver(
            WebDriver webDriver) {

        driver.set(webDriver);
    }

    public static void unload() {

        driver.remove();
    }

    @Parameters("browser")
    @BeforeMethod
    public void setup(
            @Optional("chrome") String browser) {

        String browserName =
                System.getProperty(
                        "browser",
                        browser);

        DriverFactory.initializeDriver(
                browserName);
    }

    @AfterMethod
    public void tearDown() {

        DriverFactory.quitDriver();
    }
}