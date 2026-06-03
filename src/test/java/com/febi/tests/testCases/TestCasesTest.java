package com.febi.tests.testCases;

import com.febi.base.BaseTest;
import com.febi.pages.TestCasesPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestCasesTest extends BaseTest {

    @Test
    public void testNavigateToTestCases(){
        logger.info("Verifying home page is displayed");
        System.out.println("Checking home page availability");
        Assert.assertTrue(loginPage.isHomePageDisplayed(), "Home page should be displayed");

        //Click in Test Case button
        logger.info("Clicking on Test Cases button");
        TestCasesPage testCasePage = new TestCasesPage(driver);
        testCasePage.clickTestCaseButton();

        //Verify Test cases Page is displayed
        logger.info("Validation for the Test Cases Page is displayed");
        testCasePage.verifyTestCasesPageDisplayed();
    }

}
