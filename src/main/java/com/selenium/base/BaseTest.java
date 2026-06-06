package com.selenium.base;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.selenium.factory.DriverFactory;
import com.selenium.pages.LoginPage;
import com.selenium.utils.ConfigReader;
import com.selenium.utils.WaitUtils;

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

        DriverFactory.initializeDriver(
                browser);
    }

    protected void loginToOrangeHRM() {

        getDriver().get(
                ConfigReader.getProperty(
                        "url"));

        LoginPage loginPage =
                new LoginPage(
                        getDriver());

        loginPage.login(
                "Admin",
                "admin123");
    }

    @AfterMethod
    public void tearDown(
            ITestResult result) {

        if (result.getStatus()
                == ITestResult.FAILURE) {

            System.out.println(
                    "TEST FAILED : "
                            + result.getName());

            System.out.println(
                    "ERROR : "
                            + result.getThrowable());

            try {

                TakesScreenshot screenshot =
                        (TakesScreenshot) getDriver();

                screenshot.getScreenshotAs(
                        OutputType.FILE);

            } catch (Exception e) {

                e.printStackTrace();
            }
        }

        WaitUtils.waitForSeconds(10);

        DriverFactory.quitDriver();
    }
}