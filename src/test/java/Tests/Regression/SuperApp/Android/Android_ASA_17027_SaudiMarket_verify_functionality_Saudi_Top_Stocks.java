package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.SaudiMarketPage;
import Pages.Superapp.Android.TradePadSaudiPage;
import Pages.Superapp.SanityPages.ASA_16413_SaudiMarket_OrderPlacement;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17027_SaudiMarket_verify_functionality_Saudi_Top_Stocks extends BaseTest {

    ReportManager ReportManager;

    ASA_16413_SaudiMarket_OrderPlacement verifySaudiMarketOrderPlacement;

    @Test(priority = 1)
    public void verifySaudiMarketOrderPlacement() {
        ReportManager = new ReportManager(driver);
        verifySaudiMarketOrderPlacement = new ASA_16413_SaudiMarket_OrderPlacement(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_SaudiMarket_OrderPlacement", scriptname);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSkipBtn()
                    .clickOnSaudiTab();
            new SaudiMarketPage(driver)
                    .clickTopStocks();
            BaseTest.executionStatus="Success";
            //  ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_SaudiMarket_OrderPlacement",
                    "Error on Verify_SaudiMarket_OrderPlacement: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
