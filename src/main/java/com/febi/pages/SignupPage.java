package com.febi.pages;

import com.febi.utils.ActionUtils;
import com.febi.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class SignupPage {

    private final ActionUtils action;
    private final WaitUtils wait;

    private final By signUpLogin = By.xpath("//a[@href='/login']");
    private final By signUpName = By.xpath("//input[@data-qa='signup-name']");
    private final By signUpEmail = By.xpath("//input[@data-qa='signup-email']");
    private final By signUpButton = By.xpath("//button[text()='Signup']");
    private final By accountCreationFormLocator = By.xpath("//h2/b[text()='Enter Account Information']/parent::h2");
    private final By titleDropdown_male = By.id("id_gender1");
    private final By titleDropdown_female = By.id("id_gender2");
    private final By passwordField = By.id("password");
    private final By dayDropdown = By.id("days");
    private final By monthDropdown = By.id("months");
    private final By yearDropdown = By.id("years");
    private final By firstNameField = By.id("first_name");
    private final By lastNameField = By.id("last_name");
    private final By companyNameField = By.id("company");
    private final By address1Field = By.id("address1");
    private final By address2Field = By.id("address2");
    private final By countryDropdown = By.id("country");
    private final By stateField = By.id("state");
    private final By cityField = By.id("city");
    private final By zipcodeField = By.id("zipcode");
    private final By mobileNumberField = By.id("mobile_number");
    private final By createAccountButton = By.xpath("//button[@type='submit' and text()='Create Account']");
    private final By accountCreatedText = By.xpath("//h2/b[text()='Account Created!']/parent::h2");
    private final By accountCreatedContinueButton = By.xpath("//a[text()='Continue']");
    private final By usernameVisible = By.xpath("//i[@class='fa fa-user']/following-sibling::b");
    private final By deleteButton = By.xpath("//a[@href='/delete_account']");
    private final By accountDeletedText = By. xpath("//h2/b[text()='Account Deleted!']");
    private final By iframeUsername = By.id("google_esf");
    private final By iframeCloseButton = By.xpath("//div[text()='Close']");
    private final By emailAlreadyExist = By.xpath("//p[text()='Email Address already exist!']");



    public SignupPage(WebDriver driver) {
        this.action = new ActionUtils(driver);
        this.wait = new WaitUtils(driver);
    }

    public void navigateToSignupPage(){
        wait.waitForClickable(signUpLogin);
        action.click(signUpLogin);
    }

    public void signupNewUser(String name, String email){
        wait.waitForVisible(signUpName);
        action.type(signUpName,name);
        action.type(signUpEmail,email);
        action.click(signUpButton);
    }

    public void signUpExistingUser(String name, String email){
        wait.waitForVisible(signUpName);
        action.type(signUpName,name);
        action.type(signUpEmail,email);
        action.click(signUpButton);
        Assert.assertEquals(action.getText(emailAlreadyExist), "Email Address already exist!", "Message for Email address already exist is displayed ");
    }

    public boolean isAccountCreationFormDisplayed(){
        return wait.waitForVisible(accountCreationFormLocator).isDisplayed();
    }

    public void fillAccountInfo(String title, String password, String day, String month, String year,
                                String firstName, String lastName, String company, String address1,
                                String address2, String country, String state, String city, String zipcode,
                                String mobileNumber) {

        action.click(accountCreationFormLocator);
        // Select title
        if(title.equals("Mr.")) {
            action.click(titleDropdown_male);
        }
        else {
            action.click(titleDropdown_female);
        }

        // Set password
        action.type(passwordField,password);

        // Set date of birth
        action.selectByVisibleText(dayDropdown,day);
        action.selectByVisibleText(monthDropdown,month);
        action.selectByVisibleText(yearDropdown,year);

        // Fill personal info
        action.type(firstNameField,firstName);
        action.type(lastNameField,lastName);

        // Fill company info
        action.type(companyNameField,company);

        // Fill address info
        action.type(address1Field,address1);
        action.type(address2Field,address2);

        // Select country
        action.selectByVisibleText(countryDropdown,country);

        // Fill state, city, ZIP, and mobile number
        action.type(stateField,state);
        action.type(cityField,city);
        action.type(zipcodeField,zipcode);
        action.type(mobileNumberField,mobileNumber);

    }

    /**
     * Clicks the "Create Account" button
     */
    public void clickCreateAccountButton() {
        action.jsClick(createAccountButton);
    }

    public void accountCreationSuccessful(){
        String accountCreated = wait.waitForVisible(accountCreatedText).getText();
        Assert.assertEquals(accountCreated, "ACCOUNT CREATED!", "Account got created successfully");
        action.click(accountCreatedContinueButton);
    }

    public void frameHandling(){
        action.switchToIframe(iframeUsername);
        action.click(iframeCloseButton);
        action.iframeDefaultContent();
    }

    public void usernameVisible(String name){
        String username = action.getText(usernameVisible);
        Assert.assertEquals(username, name, "Logged in username is visible");
    }

    public void deleteAccount(){
        action.click(deleteButton);
    }

    public void accountDeletedSuccessful(){
        String accountDeleted = wait.waitForVisible(accountDeletedText).getText();
        Assert.assertEquals(accountDeleted, "ACCOUNT DELETED!", "Account got deleted successfully" );
    }
}

