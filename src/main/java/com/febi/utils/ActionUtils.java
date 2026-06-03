package com.febi.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.util.List;

public class ActionUtils {
    private final WebDriver driver;
    private final WaitUtils waitUtils;

    public ActionUtils(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void click(By locator) {
        waitUtils.waitForClickable(locator).click();
    }

    public void type(By locator, String text) {
        WebElement element = waitUtils.waitForVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    public void jsClick(By locator) {
        WebElement element = waitUtils.waitForVisible(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public void hover(WebElement locator) {
        new Actions(driver).moveToElement(locator).perform();
    }

    public void scrollIntoView(By locator) {
        WebElement element = waitUtils.waitForVisible(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void scrollToFooter(){
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    public void pressEnter(By locator) {
        waitUtils.waitForVisible(locator).sendKeys(Keys.ENTER);
    }

    public void selectByVisibleText(By locator, String text) {
        new Select(waitUtils.waitForVisible(locator)).selectByVisibleText(text);
    }

    public List<WebElement> listWebElements(By locator){
        return  driver.findElements(locator);
    }

    public String getText(By locator) {
        return waitUtils.waitForVisible(locator).getText();
    }

    public void switchToIframe(By locator) {
        WebElement element = waitUtils.waitForVisible(locator);
        driver.switchTo().frame(element);
    }

    public void iframeDefaultContent(){
        driver.switchTo().defaultContent();
    }

    public void alertAccept(){
        Alert alert = waitUtils.waitForAlert();
        alert.accept();
    }
    public boolean isElementVisible(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

}
