package Tests.Android.Sanity;

import Helper.JsonReaderutils;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TradePadSaudiPage;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_16316_SaudiMarket_Buy_Limit_Order extends BaseTest {
    ReportManager reportManager;
    @Test(description = "Saudi Market || Trade || To validate Local Brokerage Trade (Buy) functionality for Limit order || Android View || ASA-16316")
    public void buyLimitOrder() throws Exception {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Local_Buy_Limit_Order",scriptname);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock("1020");
                    //.clickSellBuyToggle().clickSellBuyToggle();
            new TradePadSaudiPage(driver).enterStockQuantity("1")
                    .enterLimitPrice()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn()
                    .validateOnOrderConfirmation()
                    .clickOnViewActiveOrdersBtn();
//        new Footer(driver).clickOnHome();
            BaseTest.executionStatus="Success";
           // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        }


        catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Local_Buy_Limit_Order",
                    "Error on Verify_Local_Buy_Limit_Order: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
