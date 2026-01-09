package Tests.Android.Sanity;

import Helper.JsonReaderutils;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17110_SaudiMarket_Sell_Limit_Order extends BaseTest {
   
    ReportManager ReportManager;
    @Test(description = "Saudi Market || Trade || To validate Local Brokerage Trade (Sell) functionality for Limit order || Android View || ASA-17110")
    public void SellLimitOrder() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Local_Sell_Limit_Order",scriptname);

            new Footer(driver).clickOnMarkets();
            ReportManager.clickSkip();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock("1010");
            new TradePadSaudiPage(driver).clickOnSell().enterStockQuantity("1")
                    //.clickOnSellBtn()
                    .Sell_enterLimitPrice()
                    .clickOnPlaceOrderBtn()
                     .clickOnConfirmPlaceOrderBtn()
                    .validateOnOrderConfirmation()
                    .clickOnViewActiveOrdersBtn();
//        new Footer(driver).clickOnHome();
            BaseTest.executionStatus="Success";
            //ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Local_Sell_Limit_Order",
                    "Verify_Local_Sell_Limit_Order: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
