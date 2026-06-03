package com.febi.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.febi.constants.FrameworkConstants;

public final class ExtentManager {
    private static ExtentReports extentReports;

    private ExtentManager() {}

    public static ExtentReports getInstance() {
        if (extentReports == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter(FrameworkConstants.REPORT_PATH);
            spark.config().setReportName("Febi UI Automation Report");
            spark.config().setDocumentTitle("Automation Test Results");
            extentReports = new ExtentReports();
            extentReports.attachReporter(spark);
            extentReports.setSystemInfo("Framework", "Selenium Java TestNG");
        }
        return extentReports;
    }
}
