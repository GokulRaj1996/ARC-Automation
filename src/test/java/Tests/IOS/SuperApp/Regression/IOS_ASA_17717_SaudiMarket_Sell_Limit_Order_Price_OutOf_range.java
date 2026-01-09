package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17717_SaudiMarket_Sell_Limit_Order_Price_OutOf_range extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "LB || Create a sell limit order with price is too far from markets || IOS View")
    public void sellLimitOrder() throws Exception {
    	ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Local_Sell_Limit_Order_OutOfRange", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver).clickOnMarkets();
            new TopBar(driver).selectProductOption("all products");
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData","sellStock"))
                    .clickOnTradeBtn("LB");
            new TradePadSaudiPage(driver)
                    .clickOnSellBtn()
                    .enterStockQuantity(JsonReaderutils.getValueByKey("IOSData","sellQty"))
                    .enterLimitPrice("1")
                    .clickOnPlaceOrderBtn()
                    .verifyOnPriceRangeErrorMsg()
                    .clickOK();
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Local_Buy_Limit_Order",
                    "Error on Verify_Local_Buy_Limit_Order: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
