package Tests.Android.Sanity;

import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.SaudiMarketPage;
import Pages.Superapp.Android.Survey;
import Pages.Superapp.Android.TradePadSaudiPage;
import Pages.Superapp.Android.Footer;
import org.testng.annotations.Test;


import Pages.Superapp.SanityPages.ASA_17122_SM_Cancel_Order_android;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_17122_SM_Cancel_Order extends BaseTest {

	ReportManager ReportManager;
	ASA_17122_SM_Cancel_Order_android cancel;
	
	@Test(priority = 1)
	public void cancel_order_1() {
		ReportManager = new ReportManager(driver);
		cancel= new ASA_17122_SM_Cancel_Order_android(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			Report.ReportManager.CreateResultFile("ASA_17122_SM_Cancel_Order_android",scriptname);
			new Footer(driver).clickOnMarkets();
			new MarketsPage(driver)
					.clickOnSaudiTab()
					.searchAndClickOnStock("1020");
			new TradePadSaudiPage(driver).enterStockQuantity("1")
					.enterLimitPrice()
					.clickOnPlaceOrderBtn()
					.clickOnConfirmPlaceOrderBtn()
					.validateOnOrderConfirmation()
					.clickOnViewActiveOrdersBtn();
			Report.ReportManager.clickSkip();
			new SaudiMarketPage(driver)
					.clickCancelBtn()
					.clickConfirmlBtn()
					.validateFeedBack("Order canceled successfully");
			BaseTest.executionStatus="Success";
			//ReportManager.navigatetoHome();
			Report.ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			Report.ReportManager.LogResult("micFail", "Cancel Order","Error on Cancel Order: /n" + e.getMessage());
			e.printStackTrace();

		}
	}

}
