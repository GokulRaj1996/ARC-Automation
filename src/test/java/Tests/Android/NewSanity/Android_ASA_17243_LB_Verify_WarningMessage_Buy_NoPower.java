package Tests.Android.NewSanity;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17243_LB_Verify_WarningMessage_Buy_NoPower extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "Saudi Market || Trade || To verify Warning Message when Buy the Order with No Buying Power")
    public void verify_WarningMessage() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Regression_ASA_17243_LB_Verify_WarningMessage_Buy_NoPower", scriptname);

            new Footer(driver).clickOnMarkets();
            ReportManager.clickSkip();
            new MarketsPage(driver)
                    .clickOnSkipBtn()
                    .clickOnSaudiTab()
                    .searchAndClickOnStock("1020");
            new TradePadSaudiPage(driver).enterStockQuantity("1")
                    .clickOnPlaceOrderBtn()
                    .verifyBuyErrorMessage("You need to add cash to place the order.");
          //  ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_WarningMessage_Buy_Market_NoBuyingPower",
                    "Error Verify_WarningMessage_Buy_Market_NoBuyingPower\": /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
