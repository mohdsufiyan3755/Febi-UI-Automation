package com.febi.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.febi.utils.ActionUtils;
import com.febi.utils.WaitUtils;

public class DashboardPage {
    private final ActionUtils action;
    private final WaitUtils wait;

    private final By dashboardMarker = By.xpath("//*[contains(text(),'Dashboard') or contains(@class,'dashboard')]");
    private final By profileMenu = By.xpath("//*[contains(@class,'profile') or contains(@class,'avatar')]");
    private final By logoutButton = By.xpath("//*[contains(text(),'Logout') or contains(text(),'Sign out')]");

    public DashboardPage(WebDriver driver) {
        this.action = new ActionUtils(driver);
        this.wait = new WaitUtils(driver);
    }

    public boolean isDashboardLoaded() {
        return wait.waitForVisible(dashboardMarker).isDisplayed() || wait.waitForUrlContains("dashboard");
    }

    public void logout() {
        action.click(profileMenu);
        action.click(logoutButton);
    }
}
