package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.*;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17541_Checking_TradingSession extends BaseTest {

    ReportManager ReportManager;

    //  ASA_16383_IB_BuySell_LimitOrder verifyIBBuySellLimitOrder;

    @Test(priority = 1)
    public void verify_Checking_TradingSession() {
        ReportManager = new ReportManager(driver);
        //  verifyIBBuySellLimitOrder = new ASA_16383_IB_BuySell_LimitOrder(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Regression_Android_ASA_17541_Checking_TradingSession", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver)
                    .clickOnMarkets();
            ReportManager.clickSkip();
            new MarketsPage(driver)
                    .clickOnInternationalTab()
                    .clickOnIBRefreshButton()
                    .searchAndselect("AAPL")
                    .clickOnTrade()
                    .enterStockQuantity1("1")
                    .verify_TradingSessions()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .validateSuccessTxt();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Verify_International_Cancel_Order",
                    "Verify_International_Cancel_Order");
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_ErrorMessage_IB_BuySell_MarketOrder_InsufficientFund",
                    "Error on Verify_ErrorMessage_IB_BuySell_MarketOrder_InsufficientFund: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}
