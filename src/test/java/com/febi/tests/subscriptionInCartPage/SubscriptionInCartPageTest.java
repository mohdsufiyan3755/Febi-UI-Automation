package com.febi.tests.subscriptionInCartPage;

import com.febi.base.BaseTest;
import com.febi.pages.SubscriptionInCartPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SubscriptionInCartPageTest extends BaseTest {

    @Test
    public void testNewsletterSubscription() {

        // Verify home page is visible
        logger.info("Verifying home page is visible");
        System.out.println("Checking home page availability");
        Assert.assertTrue(loginPage.isHomePageDisplayed(), "Home page should be displayed");

        // 3. Click Cart button
        SubscriptionInCartPage subscriptionInCartPage  = new SubscriptionInCartPage(driver);
        logger.info("Click on Cart Button");
        subscriptionInCartPage.clickOnCartButton();

        // 4. Scroll down to footer
        logger.info("Scrolling to footer");
        subscriptionInCartPage.scrollToFooter();

        // 5. Verify subscription text
        logger.info("Verifying Subscription Text is visible");
        Assert.assertTrue(subscriptionInCartPage.isSubscriptionTextVisible(), "Subscription text not found");

        // 6. Enter email and subscribe
        String testEmail = "testuser@example.com";
        logger.info("Enter the subscription email and click subscribe");
        subscriptionInCartPage.subscribeToNewsletter(testEmail);

        // 7. Verify success message
        logger.info("Verifying success message is visible");
        Assert.assertTrue(subscriptionInCartPage.isSuccessMessageVisible(), "Subscription success message not displayed");
    }
}
