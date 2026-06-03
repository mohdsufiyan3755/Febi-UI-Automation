package com.febi.pages;

import com.febi.utils.ActionUtils;
import com.febi.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class TestCasesPage {
    private final ActionUtils action;
    private final WaitUtils wait;

    private final By testCasesButton = By.xpath("//a[@href='/test_cases']/i[@class='fa fa-list']");
    private final By testCasesHeading = By.xpath("//h2/b[text()='Test Cases']");

    public TestCasesPage(WebDriver driver) {
        this.action = new ActionUtils(driver);
        this.wait = new WaitUtils(driver);
    }

    public void clickTestCaseButton(){
        action.click(testCasesButton);
    }

    public void verifyTestCasesPageDisplayed() {
        wait.waitForClickable(testCasesHeading);
        String headingText = action.getText(testCasesHeading);
        Assert.assertTrue(headingText.contains("TEST CASES"), "Test Cases page not loaded correctly");
    }
}
