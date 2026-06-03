package com.febi.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.febi.utils.ActionUtils;

public class InvoicePage {
    private final ActionUtils action;

    private final By addInvoiceButton = By.xpath("//*[contains(text(),'Add Invoice') or contains(text(),'New Invoice')]");
    private final By invoiceNumberInput = By.xpath("//input[contains(@name,'invoice') or contains(@placeholder,'Invoice')]");
    private final By saveButton = By.xpath("//button[contains(.,'Save') or contains(.,'Submit')]");

    public InvoicePage(WebDriver driver) {
        this.action = new ActionUtils(driver);
    }

    public void createInvoice(String invoiceNumber) {
        action.click(addInvoiceButton);
        action.type(invoiceNumberInput, invoiceNumber);
        action.click(saveButton);
    }
}
