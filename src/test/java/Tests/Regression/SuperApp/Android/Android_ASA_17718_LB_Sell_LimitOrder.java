package Tests.Regression.SuperApp.Android;

import Helper.JsonReaderutils;
import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17718_LB_Sell_LimitOrder extends BaseTest {
    ReportManager ReportManager;
    HomePage homepage;

    PortfoliosPage portfoliosPage;

    @Test(description = "Verify_Local_Buy_Limit_Order")
    public void verifySellLimitOrder() {
        try {
            ReportManager = new ReportManager(driver);
            String scriptname = this.getClass().getSimpleName();
            Report.ReportManager.CreateResultFile("Verify_Local_Buy_Limit_Order", scriptname);
            new Footer(driver).clickOnMarkets();
            ReportManager.clickSkip();
            new MarketsPage(driver).clickOnSaudiTab()
                    .searchAndselect("1120")
                    .clickOnTrade();

            new TradePadSaudiPage(driver)
                    .clickOnSell()
                    .enterStockQuantity(JsonReaderutils.getValueByKey("Testdata", "stockQuantity"))
                   // .enterLimitPrice(JsonReaderutils.getValueByKey("Testdata", "limitPrice"))
                    .Sell_enterLimitPrice()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn()
                    //TODO: Sell order Confirmation,Sell the stocks at every time execution it seems empty stock and its may be failed
            .validateOnOrderConfirmation()
                   .clickOnViewActiveOrdersBtn();
            BaseTest.executionStatus="Success";
           // ReportManager.navigateToHomePage();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }

}
