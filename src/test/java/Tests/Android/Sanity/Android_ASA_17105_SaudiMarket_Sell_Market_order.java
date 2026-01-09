package Tests.Android.Sanity;

import Helper.JsonReaderutils;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TradePadSaudiPage;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17105_SaudiMarket_Sell_Market_order extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Saudi Market || Trade || To validate Local Brokerage Trade (Sell) functionality for Market order || Android View || ASA-17105")
    public void SellMarketOrder() throws InterruptedException {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Sell_Market_Order", scriptname);

            new Footer(driver).clickOnMarkets();
            ReportManager.clickSkip();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock("1030");
            new TradePadSaudiPage(driver).clickOnSell().enterStockQuantity(JsonReaderutils.getValueByKey("Testdata", "stockQuantity"))
                    .clickOnSellBtn()
                    .selectMarketPrice()
                    .clickOnPlaceOrderBtn()
                    // TODO:As of now we commented Following Condition due to  when we are executing, all times its going to sell the order its  seems to empty order
                    .clickOnConfirmPlaceOrderBtn()
                    .validateOnOrderConfirmation()
                    .clickOnViewActiveOrdersBtn();
//        new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            //    ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Sell_Market_Order",
                    "Error on Verify_Sell_Market_Order\": /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
