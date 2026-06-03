package com.febi.tests.logout;

import com.febi.base.BaseTest;
import com.febi.pages.LogoutPage;
import com.febi.utils.ConfigReader;
import org.testng.annotations.Test;

public class LogoutTest extends BaseTest {


    @Test(priority=1)
    public void verifyLogout() {
        logger.info("Executing valid login test");
        loginPage.navigateTologinPage();
        logger.info("Entering valid login credentials");
        loginPage.loginToApplication(ConfigReader.get("userEmail"), ConfigReader.get("password"));
        logger.info("Validating the correct user page is displayed");
        loginPage.isUserPageDisplayed();
        logger.info("Logout from the user page");
        LogoutPage logoutPage = new LogoutPage(driver);
        logoutPage.clickLogoutButton();
        logger.info("Verifying that Home Page is displayed");
        loginPage.isHomePageDisplayed();
    }

}
