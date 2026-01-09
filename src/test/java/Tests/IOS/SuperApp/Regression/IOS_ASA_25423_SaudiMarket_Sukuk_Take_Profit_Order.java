package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25423_SaudiMarket_Sukuk_Take_Profit_Order extends BaseTest {

    @Test(description = "IOS_ASA_25423_SaudiMarket_Sukuk_Take_Profit_Order")
    public void takeProfitSukuk() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        try {
            Report.ReportManager.CreateResultFile("IOS_ASA_25423_SaudiMarket_Sukuk_Take_Profit_Order", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new TopBar(driver).selectProductOption("saudi market");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData","sukukSymbol"))
                    .clickOnBuyTogglTradere();
            new TradePadSaudiPage(driver).enterStockQuantity(JsonReaderutils.getValueByKey("IOSData","sukukQty"))
                    .enterLimitPrice(JsonReaderutils.getValueByKey("IOSData","sukukPrice"))
                    .selectOrderType("takeProfit")
                    .enterActivationPrice(JsonReaderutils.getValueByKey("IOSData","sukukTakeProfit"))
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn("takeProfit")
                    .verifyOnFeedBackTitle("Order successfully placed")
                    .clickOnViewActiveOrdersBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            Report.ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "IOS_ASA_25423_SaudiMarket_Sukuk_Take_Profit_Order",
                    "Error on IOS_ASA_25423_SaudiMarket_Sukuk_Take_Profit_Order: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
