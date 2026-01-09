package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.OrdersPage;
import Pages.Superapp.Android.TopBar;
import Pages.Superapp.Android.TradePadSaudiPage;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_12567_IB_AmmendOrder_EditOrder extends BaseTest {

    SuperAppLogin superapplogin;
    ReportManager ReportManager;
    TradePadSaudiPage Trade;

    //  ASA_16383_IB_BuySell_LimitOrder verifyIBBuySellLimitOrder;

    @Test(priority = 1)
    public void verifyAmmendOrder() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        Trade = new TradePadSaudiPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Regression_ASA_12567_Verify_IB_AmmendOrder_EditOrder", scriptname);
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
                    .clickOnViewActiveOrdersBtn();
            new OrdersPage(driver).clickOnIBEditOrderButton()
                    .enterQty("plus")
                    .clickOnEditOrder_PlaceOrderButton()
                    .validateOnSuccessTxt("Edit Order Successfull");
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Regression_ASA_12567_Verify_IB_AmmendOrder_EditOrder",
                    "Error on Regression_ASA_12567_Verify_IB_AmmendOrder_EditOrder: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}
