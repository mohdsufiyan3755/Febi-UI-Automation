package com.febi.base;

import com.febi.pages.ContactUsPage;
import com.febi.pages.ProductsPage;
import com.febi.pages.SignupPage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.febi.pages.LoginPage;
import com.febi.utils.ConfigReader;

public class BaseTest {
    protected WebDriver driver;
    protected LoginPage loginPage;
    protected ContactUsPage contactUsPage;
    protected SignupPage signUpPage;
    protected ProductsPage productsPage;
    protected Logger logger = LogManager.getLogger(this.getClass());

    @BeforeMethod
    public void setUp() {
        DriverFactory.initDriver();
        driver = DriverFactory.getDriver();
        driver.get(ConfigReader.get("app.url"));
        loginPage = new LoginPage(driver);
        contactUsPage = new ContactUsPage(driver);
        signUpPage = new SignupPage(driver);
        productsPage = new ProductsPage(driver);
        logger.info("Application launched: {}", ConfigReader.get("app.url"));
        System.out.println("Application launched successfully");
    }

    @AfterMethod
    public void tearDown() {
        logger.info("Closing browser session");
        DriverFactory.quitDriver();
    }
}
