package org.pageObjects;

import org.Helpers.AssertHelper;
import org.Helpers.BasePage;
import org.Helpers.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InvestingePage extends BasePage {


    Config testConfig;


    public InvestingePage(Config testConfig)
    {
        PageFactory.initElements(testConfig.driver, this);
        this.testConfig = testConfig;
    }

    private WebElement getRowPrice(String labelText){

        String xpath = "//a[contains(@title,'"+ labelText + "')]/parent::div/following-sibling::div[1]";
        return  testConfig.driver.findElement(By.xpath(xpath));
    }


    public void verifyPriceVisible(String rowName){
//        AssertHelper.compareContains(getRowPrice("US 30", "US 500 Cash - (CFD"),);
        getRowPrice(rowName).isDisplayed();
        getRowPrice("US 500 Cash - (CFD)").isDisplayed();
        getRowPrice("Dow Jones Industrial Average").isDisplayed();
        getRowPrice("S&P 500 - (CFD)").isDisplayed();
    }

}
