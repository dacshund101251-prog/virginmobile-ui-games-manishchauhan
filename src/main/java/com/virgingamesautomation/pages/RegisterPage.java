package com.virgingamesautomation.pages;

import com.virgingamesautomation.utility.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends Utility {

    @FindBy(xpath = "//a[@title='Join Now']")
    WebElement joinNowLink;

    public void clickOnJoinNowLink() {
        clickOnElement(joinNowLink);
    }

    @FindBy(id = "email")
    WebElement emailField;

    public void enterEmail(String email) {
        sendTextToElement(emailField, email);
    }

    @FindBy(xpath = "//button[@class='rmfe-MuiButtonBase-root rmfe-MuiButton-root rmfe-MuiButton-contained rmfe-MuiButton-containedPrimary rmfe-MuiButton-containedSizeLarge rmfe-MuiButton-sizeLarge rmfe-MuiButton-fullWidth']")
    WebElement createAccountButton;

    public void ClickOnCreateAccountButton() {
        clickOnElement(createAccountButton);
    }

    @FindBy(xpath = "//div[@class='rmfe-reg-mfe190']")
    WebElement emailErrorMessage;

    public String verifyEmailErrorMessage() {
        return getTextFromElement(emailErrorMessage);
    }
}
