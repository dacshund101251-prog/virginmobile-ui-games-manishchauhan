package com.virgingamesautomation.steps;

import com.virgingamesautomation.pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class HomePageSteps {
    @Given("I am on the home page")
    public void iAmOnTheHomePage() {
    }

    @Then("I should be redirected to the {string} page")
    public void iShouldBeRedirectedToThePage(String pageTitle) {
        Assert.assertEquals(new HomePage().getTextFromPage(pageTitle),pageTitle , "Page title not display as per requirement");
    }

    @When("I click on the tab {string} in the menu")
    public void iClickOnTheTabInTheMenu(String tabName) {
        new HomePage().clickOnOnlineSlotsLink(tabName);
    }
}
