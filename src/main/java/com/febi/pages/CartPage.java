package com.febi.pages;

import com.febi.utils.ActionUtils;
import com.febi.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage {
    private final ActionUtils action;
    private final WaitUtils wait;

    private final By cartProductNames = By.cssSelector(".cart-item .product-name");
    private final By cartProductPrices = By.cssSelector(".cart-item .price");
    private final By cartProductQuantities = By.cssSelector(".cart-item .quantity");
    private final By cartTotalPrice = By.cssSelector(".total-price");

    public CartPage(WebDriver driver) {
        this.action = new ActionUtils(driver);
        this.wait = new WaitUtils(driver);
    }

    // Method to verify both products are added
    public boolean areProductsAdded() {
        List<WebElement> productNames = action.listWebElements(cartProductNames);
        return productNames.size() >= 2;
    }

    // Method to verify product prices
    public boolean verifyProductPrices(String expectedPrice1, String expectedPrice2) {
        List<WebElement> prices = action.listWebElements(cartProductPrices);
        return prices.get(0).getText().equals(expectedPrice1) && prices.get(1).getText().equals(expectedPrice2);
    }

    // Method to verify product quantities
    public boolean verifyProductQuantities(String expectedQuantity1, String expectedQuantity2) {
        List<WebElement> quantities = action.listWebElements(cartProductQuantities);
        return quantities.get(0).getText().equals(expectedQuantity1) && quantities.get(1).getText().equals(expectedQuantity2);
    }

    // Method to verify total price
    public boolean verifyTotalPrice(String expectedTotal) {
        return wait.waitForVisible(cartTotalPrice).getText().equals(expectedTotal);
    }
}
