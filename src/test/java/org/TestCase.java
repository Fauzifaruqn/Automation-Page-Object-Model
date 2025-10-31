package org;

import org.pageObjects.CheckoutPage;
import org.pageObjects.InvestingePage;
import org.pageObjects.PaymentPage;
import org.testng.annotations.Test;
import org.Helpers.Browser;
import org.Helpers.Config;
import org.Helpers.TestBase;
import org.pageObjects.MidtransHomePage;

public class TestCase extends TestBase
{
	
	@Test(dataProvider = "getTestConfig", description = "This testcase is verifying successful buy now click to Midtrans demo site")
	public void testBuyNowClick(Config testConfig)
	{
		Browser.openBrowserAndNavigateToUrl(testConfig, "https://demo.midtrans.com/");
		
		MidtransHomePage midtransHomePage = new MidtransHomePage(testConfig);
		CheckoutPage checkoutPage = new CheckoutPage(testConfig);
		PaymentPage paymentPage = new PaymentPage(testConfig);

		String priceFromHomePage = midtransHomePage.getPrice();
		midtransHomePage.verifyPrice(priceFromHomePage);
		midtransHomePage.clickBuyButton();
				checkoutPage.checkout();
				paymentPage.selectCreditCardAndFillCorrectData();
				paymentPage.sendOTP();
				midtransHomePage.VerifySuccessPayment();
		Browser.takeScreenshot(testConfig);
	}
}