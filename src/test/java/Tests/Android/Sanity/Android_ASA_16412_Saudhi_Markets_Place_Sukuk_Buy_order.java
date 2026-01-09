package Tests.Android.Sanity;

import Pages.Superapp.Android.*;
import Pages.Superapp.IOS.SuperAppLogin;
import Pages.Superapp.SanityPages.ASA_16412_Saudi_Markets_Place_Sukuk_Buy_order;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_16412_Saudhi_Markets_Place_Sukuk_Buy_order extends BaseTest {
	SuperAppLogin superapplogin;
	SukukOrderPage sukuk_order;
TradePadSaudiPage tradePadSaudiPage;
	@Test(description = "LB || Trade || Place Sukuk Buy order || Android")
	public void sukuk_place_buy()
	{
		sukuk_order=new SukukOrderPage(driver);
		tradePadSaudiPage=new TradePadSaudiPage(driver);
		String scriptname = this.getClass().getSimpleName();

		try {
			ReportManager.CreateResultFile("Place_Sukuk_Buy_order_Android", scriptname);
			new Footer(driver).clickOnDiscover();
			new DiscoverPage(driver)
					.clickOnExploreSaudiStocks();
			new SaudiMarketPage(driver).clickOnSukku();
			new MarketsPage(driver).searchAndClickOnStock("5252");
			tradePadSaudiPage.clickOnSell().enterStockQuantity("1").enterLimitPrice("100").clickOnPlaceOrderBtn();
			/*new Footer(driver).clickOnDiscover();
			new DiscoverPage(driver)
					.clickOnExploreSaudiStocks();
			new SaudiMarketPage(driver).clickOnSukku();
			new MarketsPage(driver).searchAndClickOnStock("5252");
						//	.clickSellBuyToggle().clickSellBuyToggle();
			new SaudiMarketPage(driver).enterQunatity("1").enterLimitPrice()
							.clickBuyOrderButton();
*/
			//sukuk_order.place_sukuk();
			BaseTest.executionStatus="Success";
			ReportManager.LogResult("micPass", "Place_Sukuk_Buy_order_Android", "Place_Sukuk_Buy_order_Android is working");
			//ReportManager.navigatetoHome();
			ReportManager.TestCaseExecutiveSummary();
		}
		catch (Exception e) {
			ReportManager.LogResult("micFail", "LB || Trade || Place Sukuk Buy order || Android",
					"Error on Place Sukuk Buy Order: /n" + e.getMessage());
			e.printStackTrace();

		}
	}
}
