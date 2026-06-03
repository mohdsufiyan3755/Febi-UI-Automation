package com.febi.tests.productPage;

import com.febi.base.BaseTest;
import com.febi.pages.CartPage;
import com.febi.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductPageTest extends BaseTest {

    @Test(priority=1)
    public void testProductDetails() {

        //  Verify homepage is visible
        logger.info("Verifying home page is displayed");
        System.out.println("Checking home page availability");
        Assert.assertTrue(loginPage.isHomePageDisplayed(), "Home page should be displayed");

        //  Click Products button
        logger.info("Click on Product button");

        productsPage.clickProducts();

        //  Verify Products page is visible
        logger.info("Verifying Products page is displayed");
        productsPage.verifyProductsPageDisplayed();

        //  Click View Product of first product
        logger.info("Click on first product on Product page");
        productsPage.clickViewProduct();

        //  Verify product details are visible
        logger.info("Verifying Product details page");
        productsPage.verifyProductDetails();
    }

    @Test(priority=2)
    public void searchProduct(){
        //  Verify homepage is visible
        logger.info("Verifying home page is visible");
        System.out.println("Checking home page availability");
        Assert.assertTrue(loginPage.isHomePageDisplayed(), "Home page should be displayed");

        //  Click Products button
        logger.info("Clicking on Product button");

        productsPage.clickProducts();
        // Search product and verify results
        String searchQuery = "Dress";
        productsPage.searchProduct(searchQuery);

        Assert.assertTrue(productsPage.isSearchedProductsHeaderVisible(),
                "Searched Products header not displayed");
        productsPage.areSearchResultsVisible();
    }

    @Test(priority=3)
    public void testAddProductsToCart() {

        //  Verify home page is visible
        Assert.assertTrue(loginPage.isHomePageDisplayed(), "Home page should be displayed");

        //  Click 'Products' button
        productsPage.clickProducts();

        // 4. Hover over first product and click 'Add to cart'
        productsPage.addFirstProductToCart();

        // 5. Click 'Continue Shopping' and add second product
        productsPage.addSecondProductToCart();

        // 6. Click 'View Cart' button
//        CartPage cartPage = new CartPage(driver);
        CartPage cartPage = productsPage.viewCart(driver);

        // 7. Verify both products are added to Cart
        Assert.assertTrue(cartPage.areProductsAdded(), "Products not added to cart");

        // 8. Verify prices, quantities, and total
        // Example price
        String testPrice1 = "$50.00";
        // Example price
        String testPrice2 = "$30.00";
        Assert.assertTrue(cartPage.verifyProductPrices(testPrice1, testPrice2), "Product prices do not match");
        Assert.assertTrue(cartPage.verifyProductQuantities("1", "1"), "Product quantities do not match");
        // Example total
        String expectedTotal = "$80.00";
        Assert.assertTrue(cartPage.verifyTotalPrice(expectedTotal), "Total price does not match");
    }
}
