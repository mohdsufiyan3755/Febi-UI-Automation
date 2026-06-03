package com.febi.pages;

import com.febi.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.febi.utils.ActionUtils;
import com.febi.utils.WaitUtils;
import org.testng.Assert;

public class LoginPage {
    private final ActionUtils action;
    private final WaitUtils wait;

    private final By loginPage = By.xpath("//a[@href='/login']");
    private final By loginEmail = By.xpath("//input[@data-qa='login-email']");
    private final By passwordInput = By.xpath("//input[@data-qa='login-password']");
    private final By loginButton = By.xpath("//button[@data-qa='login-button']");
    private final By userNameText = By.xpath("//i[@class='fa fa-user']/following-sibling::b");
    private final By homePageText = By.xpath("//img[@alt='Website for automation practice']");
    private final By errorMessage = By.xpath("//p[text()='Your email or password is incorrect!']");

    public LoginPage(WebDriver driver) {
        this.action = new ActionUtils(driver);
        this.wait = new WaitUtils(driver);
    }

    public void navigateTologinPage(){
        wait.waitForClickable(loginPage);
        action.click(loginPage);
    }
    public void enterEmail(String email) {
        action.type(loginEmail, email);
    }

    public void enterPassword(String password) {
        action.type(passwordInput, password);
    }

    public void clickLogin() {
        action.click(loginButton);
    }

    public void loginToApplication(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLogin();
    }


    public boolean isHomePageDisplayed(){
        return wait.waitForVisible(homePageText).isDisplayed();
    }

    public boolean isUserPageDisplayed() {
        wait.waitForVisible(userNameText).isDisplayed();
        Assert.assertEquals(ConfigReader.get("Name"), action.getText(userNameText), "Username is validated");
        return true;
    }

    public String getErrorMessage() {
        return action.getText(errorMessage);
    }
}
