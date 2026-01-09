package Tests.Android.NewSanity;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17209_LB_Verify_WarningMessage_Selling_NoStock extends BaseTest {
    ReportManager ReportManager;
    TradePadSaudiPage tradePadSaudiPage;

    @Test(description = "Saudi Market || Trade || To Verify Warning Message when sell with NoStock")
    public void verify_WarningMessage_Sell_NoStock() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        tradePadSaudiPage = new TradePadSaudiPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Regression_ASA_17209_Verify_WarningMessage_Sell_NoStock", scriptname);

            new Footer(driver).clickOnMarkets();
            ReportManager.clickSkip();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock("1030");
            tradePadSaudiPage.clickOnSell().enterStockQuantity("1");
            tradePadSaudiPage
                    .verifySellErrorMessage("There is no enough stocks in this portfolio available for sell");
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_WarningMessage_Sell_Market_Order_NoStock",
                    "Error on Verify_WarningMessage_Sell_Market_Order_NoStock\": /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
