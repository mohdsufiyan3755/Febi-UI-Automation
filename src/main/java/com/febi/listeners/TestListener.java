package com.febi.listeners;

import com.aventstack.extentreports.MediaEntityBuilder;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.febi.base.DriverFactory;
import com.febi.reports.ExtentManager;
import com.febi.utils.ScreenshotUtils;

public class TestListener implements ITestListener {
    private static final ExtentReports EXTENT = ExtentManager.getInstance();
    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {}

    @Override
    public void onTestStart(ITestResult result) {
        TEST.set(EXTENT.createTest(result.getMethod().getMethodName()));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        TEST.get().log(Status.PASS, "Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String screenshotPath = ScreenshotUtils.capture(
                DriverFactory.getDriver(),
                result.getMethod().getMethodName());

        TEST.get().fail(
                result.getThrowable(),
                MediaEntityBuilder
                        .createScreenCaptureFromPath(screenshotPath)
                        .build());
//        String screenshotPath = ScreenshotUtils.capture(DriverFactory.getDriver(), result.getMethod().getMethodName());
//        TEST.get().fail(result.getThrowable());
//        TEST.get().addScreenCaptureFromPath(screenshotPath);
//        EXTENT.flush();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        TEST.get().log(Status.SKIP, "Test skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        EXTENT.flush();
    }
}
