package com.febi.utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import com.aventstack.extentreports.gherkin.model.ScenarioOutline;
import org.apache.commons.io.FileUtils;
import org.apache.poi.hssf.usermodel.HeaderFooter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.febi.constants.FrameworkConstants;

public final class ScreenshotUtils {
    private ScreenshotUtils() {}

    public static String capture(WebDriver driver, String testName) {
        try {
            Files.createDirectories(Path.of(FrameworkConstants.SCREENSHOT_DIR));

            String filePath = System.getProperty("user.dir")+"/"+FrameworkConstants.SCREENSHOT_DIR + testName + "_" + CommonUtils.getTimestamp() + ".png";
            System.out.println("******************"+filePath);
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(src, new File(filePath));
            return filePath;
        } catch (IOException e) {
            throw new RuntimeException("Unable to capture screenshot", e);
        }
    }
}
