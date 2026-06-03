package com.febi.pages;

import com.febi.utils.ActionUtils;
import com.febi.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LogoutPage {
    private final ActionUtils action;
    private final WaitUtils wait;

    private final By logoutButton = By.xpath("//a[@href='/logout']");

    public LogoutPage(WebDriver driver){
        this.action = new ActionUtils(driver);
        this.wait = new WaitUtils(driver);
    }

    public void clickLogoutButton(){
        action.click(logoutButton);
    }
}
