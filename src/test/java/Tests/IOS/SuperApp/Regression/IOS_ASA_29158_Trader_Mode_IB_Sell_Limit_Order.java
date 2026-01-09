package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29158_Trader_Mode_IB_Sell_Limit_Order extends BaseTest {

    @Test(description = "IOS_ASA_29159_Trader_Mode_IB_Buy_Limit_Order", groups = {"regression"})
    public void SellLimitOrder() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29159_Trader_Mode_IB_Buy_Limit_Order", this.getClass().getSimpleName());
            new TopBar(driver).checkAndEnableLiteMode()
                    .checkAndSelectProductTrader("International");
            new Footer(driver).clickOnPorfolios();
            new PortfoliosPage(driver).clickOnHolding()
                   .clickOnSellBtn();
            new TradePadInternational(driver)
                    .enterStockQuantity("1")
//                    .enterStockPriceIOS("2.3")
                    .clickOnSellOrderBtn()
                    .clickOnConfirmTrader()
                    .verifyOnFeedbackText("Order Confirmation")
                    .clickOnViewActiveOrdersBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29159_Trader_Mode_IB_Buy_Limit_Order",
                    "Error on IOS_ASA_29159_Trader_Mode_IB_Buy_Limit_Order: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
