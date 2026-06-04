package com.selenium.utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {

    public static void waitForVisibility(
            WebDriver driver,
            WebElement element) {

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(10));

        wait.until(
                ExpectedConditions.visibilityOf(element));
    }

    public static void waitForClickability(
            WebDriver driver,
            WebElement element) {

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(10));

        wait.until(
                ExpectedConditions.elementToBeClickable(element));
    }

    public static void waitForSeconds(
            int seconds) {

        try {

            Thread.sleep(
                    seconds * 1000L);

        } catch (InterruptedException e) {

            e.printStackTrace();
        }
    }
}