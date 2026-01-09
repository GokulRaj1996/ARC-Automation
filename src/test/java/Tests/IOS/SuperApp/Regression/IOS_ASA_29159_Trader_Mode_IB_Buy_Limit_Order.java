package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29159_Trader_Mode_IB_Buy_Limit_Order extends BaseTest {

    @Test(description = "IOS_ASA_29159_Trader_Mode_IB_Buy_Limit_Order", groups = {"regression"})
    public void buyMarketOrder() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29159_Trader_Mode_IB_Buy_Limit_Order", this.getClass().getSimpleName());
            new TopBar(driver).clickOnProfileIcon();
            new Profile_SettingsPage(driver).enableLiteMode();
            new TopBar(driver).checkAndSelectProductTrader("International");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).clickOnIBStocksViewMoreBtn()
                    .clickOnStock("3");
//                    .clickOnBuyBtnTrader();
            new TradePadInternational(driver).clickOnSellBtn()
                    .enterStockQuantity("1")
                    .enterStockPriceIOS("205")
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmTrader()
                    .verifyOnFeedbackText("Order Confirmation")
                    .clickOnViewActiveOrdersBtn();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29159_Trader_Mode_IB_Buy_Limit_Order",
                    "Error on IOS_ASA_29159_Trader_Mode_IB_Buy_Limit_Order: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
