package com.febi.tests.subscriptionInHomePage;

import com.febi.base.BaseTest;
import com.febi.pages.SubscriptionInHomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SubscriptionInHomePageTest extends BaseTest {

    @Test
    public void testSubscriptionFunctionality(){
        //  Verify home page is visible
        SubscriptionInHomePage subscriptionInHomePage = new SubscriptionInHomePage(driver);
        Assert.assertTrue(subscriptionInHomePage.isHomePageVisible(), "Home page is not visible");
        logger.info("Home page is visible successfully");

        //  Scroll down to footer
        subscriptionInHomePage.scrollToFooterAndVerifySubscriptionText();
        logger.info("Scrolled to footer and verified 'SUBSCRIPTION' text");

        //  Enter email and click subscribe
        String testEmail = "testuser@example.com";
        subscriptionInHomePage.subscribeToNewsletter(testEmail);
        logger.info("Entered email and clicked subscribe button");

        //  Verify success message
        Assert.assertTrue(subscriptionInHomePage.isSubscriptionSuccessMessageVisible(),
                "Subscription success message not displayed");
        logger.info("Subscription successful - message verified");
    }
}
