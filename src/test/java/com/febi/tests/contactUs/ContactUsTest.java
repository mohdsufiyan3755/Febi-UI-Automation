package com.febi.tests.contactUs;

import com.febi.base.BaseTest;
import com.febi.pages.ContactUsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ContactUsTest extends BaseTest {


    @Test
    public void testContactUsForm() throws IOException {
        logger.info("Verify home page is visible");
        Assert.assertTrue(loginPage.isHomePageDisplayed(), "Home page should be displayed");

        logger.info("Click on Contact Us button");
        contactUsPage.clickContactUs();

        logger.info("Verify 'GET IN TOUCH' is visible");
        contactUsPage.verifyGetInTouchHeader();

        logger.info("Enter name, email, subject, and message");
        contactUsPage.fillForm("Test User", "test@example.com", "Test Subject", "This is a test message.");

        logger.info("Upload file");
//        Path tempFile = Files.createTempFile("testfile", ".txt");
//        Files.write(tempFile, "Test file content".getBytes());
//        contactUsPage.uploadFile(tempFile.toAbsolutePath().toString());
        String filePath = System.getProperty("user.dir") + "/testFile.txt";
        contactUsPage.uploadFile(filePath);

        logger.info("Click 'Submit' button");
        contactUsPage.submitForm();

        logger.info("Click OK button");
        contactUsPage.clickOkButton();

        logger.info("Verify success message");
        String successMessage = contactUsPage.getSuccessMessageText();
        Assert.assertEquals(successMessage, "Success! Your details have been submitted successfully.");

        logger.info("Click 'Home' button and verify home page");
        contactUsPage.clickHomeButton();
        Assert.assertTrue(loginPage.isHomePageDisplayed(), "Home page should be displayed");

    }
}
