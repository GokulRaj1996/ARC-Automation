package Tests.IOS.SuperApp.Sanity;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17111_SaudiMarket_Sell_Limit_order extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IOS_ASA_17111_SaudiMarket_Sell_Limit_order")
    public void SellLimitOrder() throws InterruptedException {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("IOS_ASA_17111_SaudiMarket_Sell_Limit_order", scriptname);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData.json","sellStock"))
                    .clickOnBuyStockBtn();
                    //.clickOnSellBtn();
            new TradePadSaudiPage(driver).enterStockQuantity(JsonReaderutils.getValueByKey("IOSData","sellQty"))
                    .enterLimitPrice(JsonReaderutils.getValueByKey("IOSData.json","sellPrice"))
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn("normal")
                    .clickOnNotNowBtn()
                    .clickOnViewActiveOrdersBtn();
            Report.ReportManager.clickSkip();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "Verify Functionality of Trade Sell for Limit Order -IOS view || ASA-17111",
                    "Error on Verify Functionality of Trade Sell for Limit Order -IOS view || ASA-17111: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
