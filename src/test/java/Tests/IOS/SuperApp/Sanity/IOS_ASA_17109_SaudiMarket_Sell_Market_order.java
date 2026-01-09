package Tests.IOS.SuperApp.Sanity;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17109_SaudiMarket_Sell_Market_order extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IOS_ASA_17109_SaudiMarket_Sell_Market_order")
    public void SellMarketOrder() throws InterruptedException {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("IOS_ASA_17109_SaudiMarket_Sell_Market_order", scriptname);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData","sellStock"))
                    .clickOnBuyStockBtn();
                   // .clickOnSellBtn();
            new TradePadSaudiPage(driver).enterStockQuantity(JsonReaderutils.getValueByKey("IOSData","sellQty"))
                    .selectMarketPrice()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn("normal")
                    .clickOnNotNowBtn()
                    .clickOnViewActiveOrdersBtn();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17109_SaudiMarket_Sell_Market_order",
                    "Error on IOS_ASA_17109_SaudiMarket_Sell_Market_order: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
