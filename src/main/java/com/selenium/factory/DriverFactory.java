package com.selenium.factory;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.selenium.base.BaseTest;
import com.selenium.utils.ConfigReader;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {

    public static void initializeDriver(String browser) {

        System.out.println(
                "Browser from TestNG : " + browser);

        WebDriver driver = null;

        switch (browser.toLowerCase()) {

        case "chrome":

            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            break;

        case "edge":

            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
            break;

        case "firefox":

            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
            break;

        default:

            throw new RuntimeException(
                    "Unsupported Browser : "
                            + browser);
        }

        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(
                        Integer.parseInt(
                                ConfigReader.getProperty(
                                        "implicitWait"))));

        BaseTest.setDriver(driver);
    }

    public static void quitDriver() {

        if (BaseTest.getDriver() != null) {

            BaseTest.getDriver().quit();

            BaseTest.unload();
        }
    }
}