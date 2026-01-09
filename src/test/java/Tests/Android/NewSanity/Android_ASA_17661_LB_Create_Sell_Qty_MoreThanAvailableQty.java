package Tests.Android.NewSanity;

import Pages.Superapp.Android.*;
import Pages.Superapp.IOS.SuperAppLogin;
import Pages.Superapp.SanityPages.ASA_16413_SaudiMarket_OrderPlacement;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17661_LB_Create_Sell_Qty_MoreThanAvailableQty extends BaseTest {

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    ASA_16413_SaudiMarket_OrderPlacement verifySaudiMarketOrderPlacement;
    SaudiMarketPage saudiMarketPage;
TradePadInternational tradePadInternational;
    @Test(priority = 1)
    public void verifySaudiMarketOrderPlacement() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifySaudiMarketOrderPlacement = new ASA_16413_SaudiMarket_OrderPlacement(driver);
        saudiMarketPage = new SaudiMarketPage(driver);
        tradePadInternational=new TradePadInternational(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Saudi_Sell_Order_QuantityHigher_HoldingStocks", scriptname);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSkipBtn()
                    .clickOnSaudiTab()
                    //.selectStock("1")
                    .searchAndClickOnStock("1020");
                 //   .clickSellBuyToggle();
                   // .clickSellBuyToggle();
            saudiMarketPage.clickMarketDepth()
                    .verify_clickPlus_Button()
                    .verifyOrderButtonDisabledOrEnabled("Enabled")
                    .verify_clickMinus_Button()
                    .verifyOrderButtonDisabledOrEnabled("Disabled")
           // tradePadInternational.verify_TradingSessions();
                   .enterQunatity("high")
                  .validateFeedBack("There is no enough stocks in this portfolio available for sell")
                    .verifyOrderButtonDisabledOrEnabled("disabled");
            BaseTest.executionStatus="Success";
            new TopBar(driver).clickOnBackBtn();
            //ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Saudi_Sell_Order_QuantityHigher_HoldingStocks",
                    "Error on Verify_Saudi_Sell_Order_QuantityHigher_HoldingStocks: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
