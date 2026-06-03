package com.febi.tests.login;

import com.febi.pages.LoginPage;
import com.febi.pages.SignupPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.febi.base.BaseTest;
import com.febi.pages.DashboardPage;
import com.febi.utils.ConfigReader;
import com.febi.utils.ExcelDataProvider;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void verifyLoginPageDisplayed() {
        logger.info("Verifying home page is displayed");
        System.out.println("Checking home page availability");
        Assert.assertTrue(loginPage.isHomePageDisplayed(), "Home page should be displayed");
    }

    @Test(priority = 2)
    public void verifyNewUserSignup() {
        logger.info("Executing new user signup test");

        // Navigate to the account creation page
        signUpPage.navigateToSignupPage();

        // Retrieve user data from configuration
        String name = ConfigReader.get("signupName");
        String email1 = ConfigReader.get("signupEmail");
        String email = "user" + System.currentTimeMillis() + "@example.com";

        // Perform signup action
        signUpPage.signupNewUser(name,email);

        // Assert that the account creation form is displayed
        Assert.assertTrue(signUpPage.isAccountCreationFormDisplayed(),
                "Account creation form should be displayed after successful signup");

        signUpPage.fillAccountInfo("Mr.", "password123", "1", "January", "1990",
                "John", "Doe", "ABC Corp", "123 Main St", "Apt 4B",
                "United States", "CA", "Los Angeles", "90001", "1234567890");

        signUpPage.clickCreateAccountButton();
        logger.info("Verifying Account creation is successful");
        signUpPage.accountCreationSuccessful();
//        logger.info("Switching to Iframe");
//        signUpPage.frameHandling();
        logger.info("Verifying Logged in username is visible");
        signUpPage.usernameVisible(name);
        logger.info("Verify Account Deletion");
        signUpPage.deleteAccount();
        logger.info("Verify Account Deletion Message is displayed");
        signUpPage.accountDeletedSuccessful();
    }

    @Test(priority = 3)
    public void verifyValidLogin() {
        logger.info("Executing valid login test");
        loginPage.navigateTologinPage();
        logger.info("Entering valid login credentials");
        loginPage.loginToApplication(ConfigReader.get("userEmail"), ConfigReader.get("password"));
        logger.info("Validating the correct user page is displayed");
        loginPage.isUserPageDisplayed();
//        Assert.assertTrue(new DashboardPage(driver).isDashboardLoaded(), "Dashboard should load after valid login");
    }

    @Test(priority = 4, dataProvider = "loginData", dataProviderClass = ExcelDataProvider.class)
    public void verifyInvalidLoginScenarios(String email, String password, String expectedResult) {
        logger.info("Executing login scenario with user: {}", email);
        loginPage.navigateTologinPage();
        loginPage.loginToApplication(email, password);
        if ("valid".equalsIgnoreCase(expectedResult)) {
            Assert.assertTrue(loginPage.isUserPageDisplayed());
        } else {
            Assert.assertFalse(loginPage.getErrorMessage().isBlank(), "Error message should be displayed");
        }
    }

    @Test(priority = 5, dataProvider = "existingUser", dataProviderClass = ExcelDataProvider.class)
    public void verifyExistingUser(String name, String email) {
        logger.info("Executing login scenario with existing user: {}", email);
        loginPage.navigateTologinPage();
        SignupPage signUpPage = new SignupPage(driver);
        signUpPage.signUpExistingUser(name,email);

    }
}
