package com.virgingamesautomation.steps;

import com.virgingamesautomation.pages.RegisterPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class RegistrationStep {
    @When("I click on the {string} button")
    public void iClickOnTheButton(String arg0) {
        new RegisterPage().clickOnJoinNowLink();
    }

    @And("I fill the wrong email field")
    public void iFillTheEmailField() {
        new RegisterPage().enterEmail("test@gmail");
    }

    @And("I create your account button")
    public void iCreateYourAccountButton() {
        new RegisterPage().ClickOnCreateAccountButton();
    }

    @Then("I verify {string} message is displayed")
    public void iVerifyMessageIsDisplayed(String errorMessage) {
        Assert.assertEquals(new RegisterPage().verifyEmailErrorMessage(),errorMessage,"Error Message not displayed");
    }
}
