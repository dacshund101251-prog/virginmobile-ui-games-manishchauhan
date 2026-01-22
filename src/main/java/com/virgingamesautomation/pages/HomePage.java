package com.virgingamesautomation.pages;

import com.virgingamesautomation.utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.Objects;

public class HomePage extends Utility {

    @FindBy(xpath = "//span[@data-tracking='{\"name\":\"Online Slots\",\"category\":\"Navigation\",\"label\":\"Top Navigation\",\"section\":\"Top Nav\",\"mvtVariant\":\"\",\"mvtCampaign\":\"\"}']")
    WebElement onlineSlotsLink;

    public void clickOnOnlineSlotsLink(String tabName) {
        driver.findElement(By.xpath("//span[@data-tracking='{\"name\":\"" + tabName + "\",\"category\":\"Navigation\",\"label\":\"Top Navigation\",\"section\":\"Top Nav\",\"mvtVariant\":\"\",\"mvtCampaign\":\"\"}']")).click();
    }

    @FindBy(xpath = "//h2[normalize-space()='Play Exclusive Games']")
    WebElement exclusiveGamesText;

    public String getTextFromPage(String PageText) {
        if (Objects.equals(PageText, "Play Exclusive Games") || Objects.equals(PageText, "Online Slots")) {
            return driver.findElement(By.xpath("//h2[normalize-space()='" + PageText + "']")).getText();
        } else {
            return driver.findElement(By.xpath("//h1[normalize-space()='" + PageText + "']")).getText();
        }

//        return getTextFromElement(exclusiveGamesText);
    }
}
