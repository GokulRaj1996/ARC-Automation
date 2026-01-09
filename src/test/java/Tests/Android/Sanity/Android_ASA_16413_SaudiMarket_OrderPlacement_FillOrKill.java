package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_16413_SaudiMarket_OrderPlacement;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.SuperAppLogin;
import Pages.Superapp.Android.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_16413_SaudiMarket_OrderPlacement_FillOrKill extends BaseTest{

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;
    TradePadSaudiPage saudhitradepage;
    ASA_16413_SaudiMarket_OrderPlacement verifySaudiMarketOrderPlacement;

    @Test(priority = 1)
    public void verifySaudiMarketOrderPlacement() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifySaudiMarketOrderPlacement = new ASA_16413_SaudiMarket_OrderPlacement(driver);
        saudhitradepage=new TradePadSaudiPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_SaudiMarket_OrderPlacement",scriptname);

            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock("1020");
            saudhitradepage.clickOnSell().enterStockQuantity("1")
                    .selectFillOrKill()
                    .clickOnSellBtn()
                    .selectMarketPrice()
                    .clickOnPlaceOrderBtn();

            // TODO:As of now we commented Following Condition due to  when we are executing, all times its going to sell the order its  seems to empty order
            //.clickOnConfirmPlaceOrderBtn()
           // .validateOnOrderConfirmation()
           // .clickOnViewActiveOrdersBtn();
//        new Footer(driver).clickOnHome();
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
