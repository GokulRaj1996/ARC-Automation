package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25417_SaudiMarket_Stop_Loss_Order extends BaseTest {
    ReportManager reportManager;
    @Test(description = "IOS_ASA_25417_SaudiMarket_Stop_Loss_Order")
    public void sellStopLossOrder() throws Exception {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25417_SaudiMarket_Stop_Loss_Order", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            new TopBar(driver).selectProductOption("saudi market");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData","sellStock"))
                    .clickOnBuyTogglTradere();
            new TradePadSaudiPage(driver).enterStockQuantity(JsonReaderutils.getValueByKey("IOSData","sellQty"))
                    .enterLimitPrice(JsonReaderutils.getValueByKey("IOSData","sellPrice"))
                    .selectMarketPrice()
                    .selectOrderType("stopLoss")
                    .enterActivationPrice(JsonReaderutils.getValueByKey("IOSData","invalidStopLoss"))
                    .verifyOnActivationPriceError("Invalid Sell Stop-Loss value. It must be lower than the current market price and within 90% below the current market price")
                    .enterValidActivationPrice(JsonReaderutils.getValueByKey("IOSData","stopLossPrice"))
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn("stopLoss")
                    .verifyOnFeedBackTitle("Order successfully placed")
                    .clickOnViewActiveOrdersBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.closeSurvey();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Local_Buy_Limit_Order",
                    "Error on Verify_Local_Buy_Limit_Order: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
