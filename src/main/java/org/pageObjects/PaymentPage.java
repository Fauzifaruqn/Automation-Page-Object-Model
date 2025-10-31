package org.pageObjects;

import org.Helpers.AssertHelper;
import org.Helpers.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.Helpers.BasePage.click;

public class PaymentPage {

    @FindBy(id = "snap-midtrans")
    private WebElement iframepayment;
    Config testConfig;

    @FindBy(className = "iframe-3ds")
    private WebElement iframeToken;

    @FindBy(id = "credit_card")
    private WebElement optionCC;

    @FindBy(xpath = "//input[contains(@autocomplete,'cc-number')]")
    private WebElement ccNumber;


    @FindBy(xpath = "//input[contains(@autocomplete,'cc-exp')]")
    private WebElement ccXp;

    @FindBy(xpath = "//input[contains(@autocomplete,'cc-csc')]")
    private WebElement creditCVV;

    @FindBy(xpath = "//button[contains(text(),'Pay now')]")
    private WebElement btnPayNow;


    @FindBy(xpath = "//button[contains(text(),'Proceed')]")
    private WebElement btnProceed;

    @FindBy(xpath = "//input[contains(@id,'otp')]")
    private WebElement inputOTP;

    @FindBy(xpath = "//button[contains(text(),'OK')]")
    private WebElement btnOk;

    public PaymentPage(Config testConfig) {
        this.testConfig = testConfig;
        PageFactory.initElements(testConfig.driver, this);
    }


    public void selectCreditCardAndFillCorrectData(){
        testConfig.driver.switchTo().frame(iframepayment);
        click(testConfig,optionCC,"Click credit card succesfully" );
        ccNumber.clear();
        ccNumber.sendKeys("4811111111111114");
        ccXp.clear();
        ccXp.sendKeys("0929");
        creditCVV.clear();
        creditCVV.sendKeys("123");
        click(testConfig, btnPayNow, "Button Paynow Successfulyy Clicked");
        click(testConfig, btnProceed, "Button Proceed clicked");




    }

    public  void sendOTP(){
        testConfig.driver.switchTo().frame(iframeToken);
        inputOTP.sendKeys("112233");
        click(testConfig, btnOk, "CLick button OK success");


    }


    
}