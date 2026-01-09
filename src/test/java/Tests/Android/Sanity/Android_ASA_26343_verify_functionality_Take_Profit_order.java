package Tests.Android.Sanity;

import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TradePadSaudiPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.SanityPages.ASA_16413_SaudiMarket_OrderPlacement;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_26343_verify_functionality_Take_Profit_order extends BaseTest {

    Report.ReportManager ReportManager;

    ASA_16413_SaudiMarket_OrderPlacement verifySaudiMarketOrderPlacement;

    @Test(description = "Check user is able to enter valid parameter in sell in tab for \"Stop Loss\" & \"")
    public void verifySaudiMarketOrderPlacement() {
        ReportManager = new ReportManager(driver);
        verifySaudiMarketOrderPlacement = new ASA_16413_SaudiMarket_OrderPlacement(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("check_Function_of_TakenOn", scriptname);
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
                    .clickTakeOn()
                    .xyCoordinates()
                    .enterActivationPrice("20")
                    .verifyTakeOn_errorMessage("Invalid Sell Take-Profit value. It must be higher than the current market price and within 200 % below the current market price")
                    .validActivationPrice("50")
                    .clickOnPlaceOrderBtn();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "check_Function_of_TakenOn", "check_Function_of_TakenOn");
            // TODO:As of now we commented Following Condition due to  when we are executing, all times its going to sell the order its  seems to empty order
            //.clickOnConfirmPlaceOrderBtn()
            // .validateOnOrderConfirmation();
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
