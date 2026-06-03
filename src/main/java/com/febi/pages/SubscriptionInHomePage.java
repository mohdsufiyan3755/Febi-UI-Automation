package com.febi.pages;

import com.febi.utils.ActionUtils;
import com.febi.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SubscriptionInHomePage {
    private final ActionUtils action;
    private final WaitUtils wait;

    private final By homePageLogo = By.xpath("//img[@src='/static/images/home/logo.png']");
    private final By subscriptionEmail = By.id("susbscribe_email");
    private final By subscribeButton = By.xpath("//button[@type='submit']");
    private final By subscriptionText = By.xpath("//h2[text()='Subscription']");
    private final By successMessage = By.cssSelector(".alert-success");


    public SubscriptionInHomePage(WebDriver driver) {
        this.action = new ActionUtils(driver);
        this.wait = new WaitUtils(driver);
    }

    // Verify home page is visible
    public boolean isHomePageVisible() {
        return wait.waitForVisible(homePageLogo).isDisplayed();
    }

    // Scroll to footer and verify subscription text
    public void scrollToFooterAndVerifySubscriptionText() {
        action.scrollIntoView(subscriptionText);
        wait.waitForVisible(subscriptionText);
    }

    // Subscribe with email
    public void subscribeToNewsletter(String email) {
        wait.waitForClickable(subscriptionEmail);
        action.type(subscriptionEmail,email);
        action.click(subscribeButton);
    }

    // Verify success message
    public boolean isSubscriptionSuccessMessageVisible() {
        return wait.waitForVisible(successMessage).isDisplayed();
    }
}
