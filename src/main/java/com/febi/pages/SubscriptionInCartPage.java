package com.febi.pages;

import com.febi.utils.ActionUtils;
import com.febi.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SubscriptionInCartPage {
    private final ActionUtils action;
    private final WaitUtils wait;

    private final By subscriptionText = By.xpath("//h2[text()='Subscription']");
    private final By emailInput = By.id("susbscribe_email");
    private final By subscribeButton = By.xpath("//button[@id='subscribe']/i");
    private final By successMessage = By.cssSelector(".alert-success.alert");
    private final By cartButton = By.xpath("//a[@href='/view_cart']/i");

    public SubscriptionInCartPage(WebDriver driver) {
        this.action = new ActionUtils(driver);
        this.wait = new WaitUtils(driver);
    }
    // Click on Cart button
    public void clickOnCartButton(){
        wait.waitForVisible(cartButton);
        action.click(cartButton);
    }

    // Method to scroll to footer
    public void scrollToFooter() {
        action.scrollToFooter();
    }

    // Method to verify subscription text
    public boolean isSubscriptionTextVisible() {
        return wait.waitForVisible(subscriptionText).isDisplayed();
    }

    // Method to enter email and subscribe
    public void subscribeToNewsletter(String email) {
        action.type(emailInput,email);
        action.click(subscribeButton);
    }

    // Method to verify success message
    public boolean isSuccessMessageVisible() {
        return wait.waitForVisible(successMessage).isDisplayed();
    }
}
