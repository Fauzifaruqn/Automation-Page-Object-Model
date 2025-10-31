package org.pageObjects;

import org.Helpers.AssertHelper;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.Helpers.BasePage;
import org.Helpers.Config;
import org.Helpers.WaitHelper;

public class MidtransHomePage extends BasePage
{
	
	@FindBy(css = ".btn.buy")
	private WebElement buyButton;

	@FindBy(xpath = "//div[contains(@class,'price')]/span[2]")
	private WebElement priceText;

	@FindBy(xpath = "//span[contains(text(),'Thank you for your purchase.')]")
	private WebElement successPaymentMessage;



	public String getPrice(){
		return priceText.getText().trim();
	}
	Config testConfig;
	
	public MidtransHomePage(Config testConfig)
	{
		PageFactory.initElements(testConfig.driver, this);
		this.testConfig = testConfig;
	}
	
	public void clickBuyButton()
	{
		AssertHelper.compareEquals(testConfig, "Midtrains Page URL","https://demo.midtrans.com/",  testConfig.driver.getCurrentUrl());
		WaitHelper.waitForElementToBeClickable(testConfig, buyButton, "waiting for buy button");

		click(testConfig, buyButton, "buyButton is being clicked here");
	}

	public void verifyPrice(String expectPrice){
		String actualPrice = priceText.getText().trim();
		AssertHelper.compareEquals(testConfig, "Price on Home Page", expectPrice, actualPrice);
	}

	public void VerifySuccessPayment() {
		testConfig.driver.switchTo().defaultContent();
		String message = successPaymentMessage.getText().trim();
		AssertHelper.compareEquals(testConfig,"message success displayed","Thank you for your purchase.", message);



}

}