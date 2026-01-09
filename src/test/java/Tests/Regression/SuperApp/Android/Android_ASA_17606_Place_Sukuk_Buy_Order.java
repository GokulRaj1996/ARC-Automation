package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Pages.Superapp.IOS.SuperAppLogin;
import Pages.Superapp.SanityPages.ASA_16412_Saudi_Markets_Place_Sukuk_Buy_order;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17606_Place_Sukuk_Buy_Order extends BaseTest {
    SuperAppLogin superapplogin;
    SukukOrderPage sukuk_order;
    TradePadSaudiPage tradePadSaudiPage;
    SaudiMarketPage saudiMarketPage;

    @Test(description = "LB || Trade || Place Sukuk Buy order || Android")
    public void sukuk_place_buy() {
        sukuk_order = new SukukOrderPage(driver);
        tradePadSaudiPage = new TradePadSaudiPage(driver);
        saudiMarketPage = new SaudiMarketPage(driver);
        String scriptname = this.getClass().getSimpleName();

        try {
            ReportManager.CreateResultFile("Android_ASA_17606_Place_Sukuk_Buy_order_Android", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            /*new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnExploreSaudiStocks();*/

            new Footer(driver).clickOnMarkets();
            new SaudiMarketPage(driver)
                    .clickOnSaudiMarketTab().clickOnSukku();

            new MarketsPage(driver).searchAndClickOnStock("5252");
            tradePadSaudiPage.clickOnSell().enterStockQuantity("1000").enterLimitPrice("100")
                                        .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn()
                    .validateOnOrderConfirmation();
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Place_Sukuk_Buy_order_Android", "Place_Sukuk_Buy_order_Android is working");
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "LB || Trade || Place Sukuk Buy order || Android",
                    "Error on Place Sukuk Buy Order: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
