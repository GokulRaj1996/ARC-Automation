package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29160_Trader_Mode_LB_Buy_Market_Order extends BaseTest {

    @Test(description = "IOS_ASA_29160_Trader_Mode_LB_Buy_Market_Order", groups = {"regression"})
    public void buyMarketOrder() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29160_Trader_Mode_LB_Buy_Market_Order", this.getClass().getSimpleName());
            new TopBar(driver).checkAndEnableLiteMode()
                    .checkAndSelectProductTrader("Saudi Market");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).clickOnLBStocksViewMoreBtn()
                    .searchAndClickOnStockTrader(JsonReaderutils.getValueByKey("IOSData","buyStock"))
                    .clickOnBuyBtnTrader();
            new TradePadSaudiPage(driver).enterStockQuantity("1")
                    .selectMarketPrice()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn()
                    .verifyOnFeedBackTitle("Order successfully placed")
                    .clickOnViewActiveOrdersBtn();
            ReportManager.clickSkip();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29160_Trader_Mode_LB_Buy_Market_Order",
                    "Error on IOS_ASA_29160_Trader_Mode_LB_Buy_Market_Order: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
