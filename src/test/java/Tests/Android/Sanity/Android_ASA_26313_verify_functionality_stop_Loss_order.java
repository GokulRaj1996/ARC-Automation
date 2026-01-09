package Tests.Android.Sanity;

import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TradePadSaudiPage;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_26313_verify_functionality_stop_Loss_order extends BaseTest {
    Report.ReportManager ReportManager;

    @Test(description = "Check user is able to enter valid parameter in sell in tab for \"Stop Loss\" & \"")
    public void verifySaudiMarketOrderPlacement() {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Stop_Loss_Sell", scriptname);
            new Footer(driver).clickOnMarkets();
            ReportManager.clickSkip();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndselect("1020");

            new TradePadSaudiPage(driver)
                    .clickOnSell()
                    .enterStockQuantity("1")
                    .Toggle_Market()
                    .clickOrderType()
                    .clickStopLoss()
                    .xyCoordinates()
                    .enterActivationPrice("1")
                    .verifyStoploss_errorMessage("Invalid Sell Stop-Loss value. It must be lower than the current market price and within 90% below the current market price")
                    .enterActivationPrice("5")
                    .clickOnPlaceOrderBtn();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Verify_Stop_Loss_Sell", "Verify_Stop_Loss_Sell");
            // TODO:As of now we commented Following Condition due to  when we are executing, all times its going to sell the order its  seems to empty order
                    /*.clickOnConfirmPlaceOrderBtn()
                    .validateOnOrderConfirmation();*/
            // .clickOnViewActiveOrdersBtn();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Stop_Loss_Sell",
                    "Error on Verify_SaudiMarket_OrderPlacement: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
