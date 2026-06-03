package com.febi.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.febi.utils.ActionUtils;

public class VendorPage {
    private final ActionUtils action;

    private final By addVendorButton = By.xpath("//*[contains(text(),'Add Vendor') or contains(text(),'New Vendor')]");
    private final By vendorNameInput = By.xpath("//input[contains(@name,'vendor') or contains(@placeholder,'Vendor')]");
    private final By saveButton = By.xpath("//button[contains(.,'Save') or contains(.,'Submit')]");

    public VendorPage(WebDriver driver) {
        this.action = new ActionUtils(driver);
    }

    public void createVendor(String vendorName) {
        action.click(addVendorButton);
        action.type(vendorNameInput, vendorName);
        action.click(saveButton);
    }
}
