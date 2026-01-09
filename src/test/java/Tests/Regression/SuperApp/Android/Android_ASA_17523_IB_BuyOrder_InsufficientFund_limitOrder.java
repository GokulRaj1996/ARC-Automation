package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TopBar;
import Pages.Superapp.Android.TradePadSaudiPage;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17523_IB_BuyOrder_InsufficientFund_limitOrder extends BaseTest {

    SuperAppLogin superapplogin;
    ReportManager ReportManager;
    TradePadSaudiPage Trade;

    //  ASA_16383_IB_BuySell_LimitOrder verifyIBBuySellLimitOrder;

    @Test(priority = 1)
    public void verifyInsufficientbalance() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        Trade=new TradePadSaudiPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Regression_ASA_17526_Verify_IB_BuySell_MarketOrder_InsufficientFund", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            new MarketsPage(driver)
                    .clickOnMarkets()
                    .clickOnInternationalTab()
                    .clickOnIBRefreshButton()
                    .searchAndselect("AAPL")
                    .clickOnTrade()
                    .enterStockQuantity1("1")
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .verifyErrorMessage("Not Enough buying power.");
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_IB_BuySell_MarketOrder_InsufficientFund",
                    "Error on Verify_IB_BuySell_MarketOrder_InsufficientFund: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}
