package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17629_LB_Verify_Create_Sell_marketOrder_NoStocks extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "Saudi Market || Trade || To verify Warning Message when Buy the Order with No Buying Power")
    public void verify_WarningMessage() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Regression_ASA_17629_LB_Verify_Create a Sell Order_NoStocks", scriptname);

            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSkipBtn()
                    .clickOnSaudiTab()
                    .searchAndClickOnStock("1030");
            new TradePadSaudiPage(driver).clickOnSell().enterStockQuantity("1")
                    .verifySellErrorMessage("There is no enough stocks in this portfolio available for sell");
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_WarningMessage_Buy_Market_NoBuyingPower",
                    "Error Verify_WarningMessage_Buy_Market_NoBuyingPower\": /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
