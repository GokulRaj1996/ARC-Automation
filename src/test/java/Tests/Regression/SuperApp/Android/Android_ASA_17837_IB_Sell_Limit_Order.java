package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;

import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17837_IB_Sell_Limit_Order extends BaseTest {

    MarketsPage marketsPage;
    Footer footer;

    @Test(description = "IB || Place order || Verify if user is able to place sell Limit order || Android View")
    public void verifyIBBuySellMarketOrder() {
        marketsPage = new MarketsPage(driver);
        footer = new Footer(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_17837_user_able_to_place_sell_Limit_order", scriptname);
             marketsPage
                    .clickOnMarkets()
                    .clickOnInternationalTab()
                    .clickOnIBRefreshButton()
                    .searchAndselect("AAPL")
                    .clickOnTrade()
                    .clickOnSellIntBtn()
                    .enterStockQuantity1("1")
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .clickOnViewActiveOrdersBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Android_ASA_17837_user_able_to_place_sell_Limit_order", "user_able_to_place_sell_Limit_order is working ");
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "user is able to place sell Limit order",
                    "Error on user is able to place sell Limit order: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
