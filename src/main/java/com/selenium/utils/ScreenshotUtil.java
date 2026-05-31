package com.selenium.utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.selenium.base.BaseTest;

public class ScreenshotUtil {

    public static String captureScreenshot(String testName) {

        File source = ((TakesScreenshot) BaseTest.getDriver())
                .getScreenshotAs(OutputType.FILE);

        String destination =
                "screenshots/" + testName + ".png";

        try {

            Files.copy(
                    source.toPath(),
                    new File(destination).toPath(),
                    StandardCopyOption.REPLACE_EXISTING);

        } catch (IOException e) {

            e.printStackTrace();
        }

        return destination;
    }
}