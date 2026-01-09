package Tests.IOS.SuperApp.Sanity;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_16317_SaudiMarket_Buy_Market_order extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IOS_ASA_16317_SaudiMarket_Buy_Market_order")
    public void BuyIntMarketOrder() throws InterruptedException {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("IOS_ASA_16317_SaudiMarket_Buy_Market_order", scriptname);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData","buyStock"))
                    .clickOnBuyStockBtn();
            new TradePadSaudiPage(driver).enterStockQuantity(JsonReaderutils.getValueByKey("IOSData","buyQty"))
                    .selectMarketPrice()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn("normal")
                    .clickOnNotNowBtn()
                    .validateOnOrderConfirmationIOS()
                    .clickOnViewActiveOrdersBtn();
            BaseTest.executionStatus="Success";
            new Footer(driver).clickOnHome();
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "IOS_ASA_16317_SaudiMarket_Buy_Market_order",
                    "Error on  validate Local Brokerage Trade (Buy) functionality for Market order || IOS View || ASA-16317: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}