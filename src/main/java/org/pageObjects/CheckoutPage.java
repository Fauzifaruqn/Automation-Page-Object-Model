package org.pageObjects;

import org.Helpers.AssertHelper;
import org.Helpers.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import static org.Helpers.BasePage.click;


public class CheckoutPage {


//    Config testConfig;
    @FindBy(xpath = "//div[contains(@class,'cart-head')][1]")
    private WebElement chartTitle;

    @FindBy(xpath = "//div[contains(@class,'cart-checkout')]")
    private WebElement checkoutBtn;

    Config testConfig;

    public CheckoutPage(Config testConfig)
    {
        PageFactory.initElements(testConfig.driver, this);
        this.testConfig = testConfig;
    }

    private  WebElement getCustomerDetails(String labelText){
        String xpath = "//td[contains(text(),'" + labelText +"')]/following-sibling::td/*";
        return  testConfig.driver.findElement(By.xpath(xpath));
    }

    public void updateCustomerDetails(String name, String email, String phone, String city) {
        getCustomerDetails("Name").clear();
        getCustomerDetails("Name").sendKeys(name);

        getCustomerDetails("email").clear();
        getCustomerDetails("email").sendKeys(email);

        getCustomerDetails("phone").clear();
        getCustomerDetails("phone").sendKeys(phone);

        click(testConfig,checkoutBtn, "Click button checkkout successfully");

    }

    public void checkout(){
        click(testConfig,checkoutBtn, "Click button checkkout successfully");
    }



}
