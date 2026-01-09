package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TradePadSaudiPage;
import Pages.Superapp.Android.TradersModePage_SP24;
import Pages.Superapp.SanityPages.ASA_16413_SaudiMarket_OrderPlacement;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29133_TradersMode_SaudiMarket_Buy_Sell_Page extends BaseTest {

    ReportManager ReportManager;

    ASA_16413_SaudiMarket_OrderPlacement verifySaudiMarketOrderPlacement;

    @Test(priority = 1)
    public void verify_TradersMode_SaudiMarket_Buy_Sell_Page() {
        ReportManager = new ReportManager(driver);
        verifySaudiMarketOrderPlacement = new ASA_16413_SaudiMarket_OrderPlacement(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Regression_Android_ASA_29133_verify_TradersMode_SaudiMarket_Buy_Sell_Page", scriptname);
         new TradersModePage_SP24(driver).clickOnSelectedProductsDropDown()
                 .selectProducts("Saudi")
                 .Validate_SelectedProducts("Saudi");
            new MarketsPage(driver)
                    .searchAndClickOnStock("1010");
            new TradePadSaudiPage(driver).enterStockQuantity("1");
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify_TradersMode_SaudiMarket_Buy_Sell_Page",
                    "Error on verify_TradersMode_SaudiMarket_Buy_Sell_Page: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
