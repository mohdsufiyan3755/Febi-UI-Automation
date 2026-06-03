package com.febi.tests.dashboard;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.febi.base.BaseTest;
import com.febi.pages.DashboardPage;
import com.febi.utils.ConfigReader;

public class DashboardTest extends BaseTest {
    private DashboardPage dashboardPage;

    @BeforeMethod
    public void loginBeforeDashboardTests() {
        loginPage.loginToApplication(ConfigReader.get("username"), ConfigReader.get("password"));
        dashboardPage = new DashboardPage(driver);
    }

    @Test
    public void verifyDashboardLoad() {
        logger.info("Verifying dashboard load");
        Assert.assertTrue(dashboardPage.isDashboardLoaded(), "Dashboard should be loaded");
    }
}
