package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25420_SaudiMarket_Take_Profit_Order extends BaseTest {
    @Test(description = "IOS_ASA_25420_SaudiMarket_Take_Profit_Order")
    public void sellTakeProfitOrder() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25420_SaudiMarket_Take_Profit_Order", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new TopBar(driver).selectProductOption("saudi market");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData","sellStock"))
                    .clickOnBuyTogglTradere();
            new TradePadSaudiPage(driver).enterStockQuantity(JsonReaderutils.getValueByKey("IOSData","sellQty"))
//                    .enterLimitPrice(JsonReaderutils.getValueByKey("IOSData","sellPrice"))
                    .selectMarketPrice()
                    .selectOrderType("takeProfit")
                    .enterActivationPrice(JsonReaderutils.getValueByKey("IOSData","invalidTakeProfit"))
                    .verifyOnActivationPriceError("Invalid Sell Take-Profit value. It must be higher than the current market price and within 200 % below the current market price")
                    .enterValidActivationPrice(JsonReaderutils.getValueByKey("IOSData","takeProfitPrice"))
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn("takeProfit")
                    .verifyOnFeedBackTitle("Order successfully placed")
                    .clickOnViewActiveOrdersBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.closeSurvey();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25420_SaudiMarket_Take_Profit_Order",
                    "Error on IOS_ASA_25420_SaudiMarket_Take_Profit_Order: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
