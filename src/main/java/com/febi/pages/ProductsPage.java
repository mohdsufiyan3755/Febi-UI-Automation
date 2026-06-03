package com.febi.pages;

import com.febi.utils.ActionUtils;
import com.febi.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import java.util.List;

public class ProductsPage {
    private final ActionUtils action;
    private final WaitUtils wait;

    private final By productsButton = By.xpath("//a[contains(text(), 'Products')]");
    private final By productsPageHeading = By.xpath("//h2[contains(text(), 'All Products')]");
    private final By viewProductButton = By.xpath("(//a[contains(text(), 'View Product')])[1]");
    private final By productName = By.xpath("//div[@class='product-information']/h2");
    private final By productCategory = By.xpath("//p[contains(text(), 'Category:')]");
    private final By productPrice = By.xpath("//span[contains(text(),'Rs.')]");
    private final By productAvailability = By.xpath("//p/b[contains(text(), 'Availability:')]");
    private final By productCondition = By.xpath("//p/b[contains(text(), 'Condition:')]");
    private final By productBrand = By.xpath("//p/b[contains(text(), 'Brand:')]");
    private final By searchInput = By.id("search_product");
    private final By searchButton = By.id("submit_search");
    private final By searchedProductsHeader = By.xpath("//h2[contains(text(), 'Searched Products')]");
    private final By productItems = By.xpath("//div[@class='productinfo text-center']");
    private final By productAllItems = By.xpath("//div[@class='productinfo text-center']");
    private final By addToCartButtons = By.cssSelector(".add-to-cart");
    private final By continueShoppingButton = By.id("continue-shopping");
    private final By viewCartButton = By.xpath("//a[contains(text(), 'View Cart')]");
//    private final By iframeViewProducts = By.xpath("//iframe[@id='aswift_1']");

    public ProductsPage(WebDriver driver) {
        this.action = new ActionUtils(driver);
        this.wait = new WaitUtils(driver);
    }

    // Method to click Products button
    public void clickProducts() {
        action.click(productsButton);
    }

    // Method to verify Products page is visible
    public void verifyProductsPageDisplayed() {
        wait.waitForVisible(productsPageHeading);
        String headingText = action.getText(productsPageHeading);
//        Assert.assertEquals(headingText, "ALL PRODUCTS", "Product page loaded correctly");
        Assert.assertTrue(headingText.contains("ALL PRODUCTS"), "Products page not loaded correctly");
    }

    // Method to click View Product of first product
    public void clickViewProduct() {
        action.scrollIntoView(viewProductButton);
//        action.switchToIframe(iframeViewProducts);
        wait.waitForClickable(viewProductButton);
        action.click(viewProductButton);
//        action.iframeDefaultContent();
    }

    // Method to verify product details are visible
    public void verifyProductDetails() {
        wait.waitForVisible(productName);
        Assert.assertTrue(action.isElementVisible(productName), "Product name not visible");
        Assert.assertTrue(action.isElementVisible(productCategory), "Product category not visible");
        Assert.assertTrue(action.isElementVisible(productPrice), "Product price not visible");
        Assert.assertTrue(action.isElementVisible(productAvailability), "Product availability not visible");
        Assert.assertTrue(action.isElementVisible(productCondition), "Product condition not visible");
        Assert.assertTrue(action.isElementVisible(productBrand), "Product brand not visible");
    }

    // Method to perform search
    public void searchProduct(String productName) {
        wait.waitForVisible(searchInput);
        action.type(searchInput, productName);
        action.click(searchButton);
    }

    // Verification methods
    public boolean isSearchedProductsHeaderVisible() {
        return wait.waitForVisible(searchedProductsHeader).isDisplayed();
    }

    public void areSearchResultsVisible() {
       Assert.assertFalse(wait.waitForAllVisible(productItems).isEmpty(), "No Search Results found") ;
    }

    // Method to add first product to cart
    public void addFirstProductToCart() {
        wait.waitForAllVisible(productAllItems);
        WebElement firstProduct = action.listWebElements(productAllItems).get(0);
        action.hover(firstProduct);
        wait.waitForVisible(addToCartButtons);
        action.scrollIntoView(addToCartButtons);
        WebElement addToCart = firstProduct.findElement(addToCartButtons);
        addToCart.click();
        wait.waitForClickable(continueShoppingButton).click();
    }

    // Method to add second product to cart
    public void addSecondProductToCart() {
        WebElement secondProduct = action.listWebElements(productAllItems).get(1);
        action.hover(secondProduct);
        WebElement addToCart = secondProduct.findElement(addToCartButtons);
        addToCart.click();
        wait.waitForClickable(viewCartButton).click();
    }

    // Method to navigate to Cart page
    public CartPage viewCart(WebDriver driver) {
        action.click(viewCartButton);
        return new CartPage(driver);
    }

}
