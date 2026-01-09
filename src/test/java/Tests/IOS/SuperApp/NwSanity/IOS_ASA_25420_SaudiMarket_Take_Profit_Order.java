package Tests.IOS.SuperApp.NwSanity;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25420_SaudiMarket_Take_Profit_Order extends BaseTest {
    ReportManager reportManager;
    @Test(description = "IOS_ASA_25420_SaudiMarket_Take_Profit_Order")
    public void sellTakeProfitOrder() throws Exception {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            reportManager.CreateResultFile("IOS_ASA_25420_SaudiMarket_Take_Profit_Order", scriptname);
            new Footer(driver).clickOnMarkets();
            new TopBar(driver).selectProductOption("all products");
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData","sellStock"))
                    .clickOnSellBtn();
            new TradePadSaudiPage(driver).enterStockQuantity(JsonReaderutils.getValueByKey("IOSData","sellQty"))
//                    .enterLimitPrice(JsonReaderutils.getValueByKey("IOSData","sellPrice"))
                    .selectOrderType("takeProfit")
                    .enterActivationPrice(JsonReaderutils.getValueByKey("IOSData","invalidTakeProfit"))
                    .verifyOnActivationPriceError("Invalid Sell Take-Profit value. It must be higher than the current market price and within 200 % below the current market price")
                    .enterValidActivationPrice(JsonReaderutils.getValueByKey("IOSData","takeProfitPrice"))
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn("takeProfit")
                    .verifyOnFeedBackTitle("Order successfully placed")
                    .clickOnViewActiveOrdersBtn();
            BaseTest.executionStatus = "Success";
            reportManager.closeSurvey();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25420_SaudiMarket_Take_Profit_Order",
                    "Error on IOS_ASA_25420_SaudiMarket_Take_Profit_Order: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
