package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.SaudiMarketPage;
import Pages.Superapp.Android.TradePadSaudiPage;
import Pages.Superapp.IOS.SuperAppLogin;
import Pages.Superapp.SanityPages.ASA_16413_SaudiMarket_OrderPlacement;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17448_LB_Validate_Sell_Qty_HigherFromStock extends BaseTest {

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    ASA_16413_SaudiMarket_OrderPlacement verifySaudiMarketOrderPlacement;
    SaudiMarketPage saudiMarketPage;

    @Test(priority = 1)
    public void verifySaudiMarketOrderPlacement() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifySaudiMarketOrderPlacement = new ASA_16413_SaudiMarket_OrderPlacement(driver);
        saudiMarketPage = new SaudiMarketPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Saudi_Sell_Order_QuantityHigher_HoldingStocks", scriptname);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock("1020");
            new TradePadSaudiPage(driver).clickOnSell();
            saudiMarketPage.enterQunatity("high")
                    .validateFeedBack("There is no enough stocks in this portfolio available for sell")
                    .verifyOrderButtonDisabledOrEnabled("disabled");
            BaseTest.executionStatus = "Success";
            //  ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Saudi_Sell_Order_QuantityHigher_HoldingStocks",
                    "Error on Verify_Saudi_Sell_Order_QuantityHigher_HoldingStocks: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
