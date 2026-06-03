package com.febi.pages;

import com.febi.utils.ActionUtils;
import com.febi.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class ContactUsPage {
    private final ActionUtils action;
    private final WaitUtils wait;

    //Locators
    private final By contactUsButton = By.xpath("//a[@href= '/contact_us']");
    private final By getInTouchHeader = By.xpath("//h2[contains(text(), 'Get In Touch')]");
    private final By nameField = By.name("name");
    private final By emailField = By.name("email");
    private final By subjectField = By.name("subject");
    private final By messageField = By.name("message");
    private final By uploadFileInput = By.name("upload_file");
    private final By submitButton = By.xpath("//input[@type='submit']");
    private final By successMessage = By.xpath("//div[@class='status alert alert-success']");
    private final By homeButton = By.xpath("//i[@class= 'fa fa-angle-double-left']");
    private final By okButton = By.xpath("//button[contains(text(), 'OK')]");

    //Constructor
    public ContactUsPage(WebDriver driver) {
        this.action = new ActionUtils(driver);
        this.wait = new WaitUtils(driver);
    }
    //Methods
    public void clickContactUs() {
        wait.waitForClickable(contactUsButton);
        action.click(contactUsButton);
    }

    public void verifyGetInTouchHeader() {
        wait.waitForVisible(getInTouchHeader);
    }

    public void fillForm(String name, String email, String subject, String message) {
        action.type(nameField,name);
        action.type(emailField,email);
        action.type(subjectField,subject);
        action.type(messageField,message);
    }

    public void uploadFile(String filePath) {
        wait.waitForPresence(uploadFileInput);
        action.type(uploadFileInput,filePath);
    }

    public void submitForm() {
        action.click(submitButton);
    }

    public void clickOkButton() {
        try {
            action.alertAccept();
        } catch (Exception e) {
            // If no alert, click OK button on page
            action.click(okButton);
        }
    }

    public String getSuccessMessageText() {
        wait.waitForVisible(successMessage);
        return action.getText(successMessage);
    }

    public void clickHomeButton() {
        action.click(homeButton);
    }
}
