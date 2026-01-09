package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.SaudiMarketPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17547_Validate_Functionality_LimitOrder_LessThanRange extends BaseTest {
    ReportManager ReportManager;
    SaudiMarketPage saudiMarketPage;

    @Test(description = "Saudi Market || Trade || To Verify Error Message When Enter the LimitPrice LessThan StockRange")
    public void priceLimitFarAway_StockRange() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Regression_ASA_17547_Validate_LimitOrder_LessThanRang_Functionality", scriptname);
            saudiMarketPage = new SaudiMarketPage(driver);
            new Footer(driver).clickOnMarkets();

            new MarketsPage(driver)
                    .clickOnSkipBtn()
                    .clickOnSaudiTab()
                    .searchAndClickOnStock("1020");
            saudiMarketPage.enterStockQty()
                    .enterLimitPrice_FarValue_Range()
                    .clickBuyOrderButton()
                    .validateFeedBack("Price limit is too far away from market price")
                    .clickOkButton()
                    .enterLimitPrice_LessValue_Range()
                    .clickBuyOrderButton()
                    .validateFeedBack("Price limit is too far away from market price.")
                    .clickOkButton();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_ErrorMesssage_Sell_Market_Order_LessThanRange",
                    "Error on Verify_ErrorMesssage_Sell_Market_Order_LessThanRange\": /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
