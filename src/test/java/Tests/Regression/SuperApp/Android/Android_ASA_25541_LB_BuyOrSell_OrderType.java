package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import net.bytebuddy.asm.Advice;
import org.testng.annotations.Test;

public class Android_ASA_25541_LB_BuyOrSell_OrderType extends BaseTest {

    ReportManager ReportManager;
    HomePage homepage;

    TradePadSaudiPage tradePadSaudiPage;

    @Test(description = "LB ||Saudi Market - Trade Pad || Place buy/sell with all order type ")
    public void verifyConditionalOrder() {

        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Saudi_BuyOrSell_OrderType", scriptName);
            ReportManager = new ReportManager(driver);
            tradePadSaudiPage = new TradePadSaudiPage(driver);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).clickOnSkipBtn()
                    .clickOnSaudiTab()
                    .searchAndClickOnStock("1040");
            tradePadSaudiPage.enterStockQuantity("1")
                    .enterLimitPrice();
            //  tradePadSaudiPage.updateValidity(1);
            tradePadSaudiPage
                    .selectOrderType("Normal Order(Fill)", 1, 1, 1)
                    .clickOnPlaceAnotherOrderBtn()
                    . enterStockQuantity("1")
                    .enterLimitPrice()
                    .enterLimitPrice()
                    .selectOrderType("Conditional Order", 1, 1, 1)
                    .clickOnPlaceAnotherOrderBtn()
                    . enterStockQuantity("1")
                    .enterLimitPrice()
                    .selectOrderType("Deferred Order", 1, 1, 1)
                    .clickOnPlaceAnotherOrderBtn();
           /* tradePadSaudiPage.clickOnSharePrice();
            tradePadSaudiPage*/


            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
