package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17513_Global_Trade extends BaseTest {
    ReportManager ReportManager;
    InternationalTradePage intlpage;
    DiscoverPage discoverpage;
    Footer footer;
    SaudiMarketPage saudhimarket;
    MarketsPage marketsPage;
    DiscoverPage discover;
    TradePadSaudiPage tradePadSaudiPage;
    @Test(description = "To_verify_functionality_of_Orders_from_quick_navigation_trade_global")
    public void tradeGlobal() {
        String scriptname = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("To_verify_functionality_of_Orders_from_quick_navigation_trade_global", scriptname);
            new Pages.Superapp.Android.Footer(driver)
                    .clickOnTradeBtn("Global");
            new MarketsPage(driver)
                    .searchAndselect("AAPL")
                    //.clickOnTrade()
                    //.ClickOnBuy()
                    .enterStockQuantity1("1")
                    //.selectLimitPriceIB()
                    //.enterStockPrice("200")
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn();

            /*new TradePadInternational(driver).clickOnQtyPlusBtn()
                    .enterStockPrice("189")
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn();
            new Survey(driver).closeSurvey();*/
            new TradePadInternational(driver).clickOnViewActiveOrdersBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "verify_functionality_of_Orders_from_quick_navigation_trade_global", "verify_functionality_of_Orders_from_quick_navigation_trade_global");
            // new TopBar(driver).clickOnBackTradeBtn();
            // new Footer(driver).clickOnHome();
           // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Buy Limit international Order",
                    "Error on Verify Buy Limit international Order: /n" + e.getMessage());
            e.printStackTrace();
        }


    }

}
