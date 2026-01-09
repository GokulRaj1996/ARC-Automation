package Tests.Android.NewSanity;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.SaudiMarketPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17249_PriceLimitFarAway_StockRange extends BaseTest {
    ReportManager reportManager;
SaudiMarketPage saudiMarketPage;
    @Test(description = "Saudi Market || Trade || To Verify Error Message When Enter the LimitPrice Far Away from StockRange")
    public void priceLimitFarAway_StockRange() throws InterruptedException {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Sell_Market_Order", scriptname);
saudiMarketPage=new SaudiMarketPage(driver);

           new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock("1010");
            saudiMarketPage.enterQunatity("Custom")
                    .enterLimitPrice_FarValue_Range();
            //.clickOnBuyStockBtn();
            //  .clickSellBuyToggle();

         /*   new TradePadSaudiPage(driver).enterStockQuantity("1")
                    .verifyBuyErrorMessage("Insufficient cash: Estimated amount greater than buying power");*/
           // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_ErrorMessage_Sell_Market_Order_FarAwayPrice_Stockrange",
                    "Error on Verify ErrorMessage_Sell_Market_Order_FarAwayPrice_Stockrange\": /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
