package com.selenium.utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {

	public static WebElement waitForVisibility(WebDriver driver, By locator) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public static WebElement waitForClickability(WebDriver driver, By locator) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}

	public static void clickUsingActions(WebDriver driver, By locator) {

		WebElement element = waitForClickability(driver, locator);

		Actions actions = new Actions(driver);

		actions.moveToElement(element).click().perform();
	}

	public static void waitForSeconds(int seconds) {

		try {

			Thread.sleep(seconds * 1000L);

		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}
}