package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TopBar;
import Pages.Superapp.Android.TradePadSaudiPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.SanityPages.ASA_16413_SaudiMarket_OrderPlacement;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25419_check_Function_of_TakenOn extends BaseTest {


    Report.ReportManager ReportManager;

    ASA_16413_SaudiMarket_OrderPlacement verifySaudiMarketOrderPlacement;

    @Test(description = "Check user is able to enter valid parameter in sell in tab for \"Stop Loss\" & \"")
    public void verifySaudiMarketOrderPlacement() {
        ReportManager = new ReportManager(driver);
        verifySaudiMarketOrderPlacement = new ASA_16413_SaudiMarket_OrderPlacement(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Regression_ASA_25419_check_Function_of_TakenOn", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver).clickOnMarkets();
            ReportManager.clickSkip();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndselect("1010")
                    .clickOnTrade();
            new TradePadSaudiPage(driver)
                    .clickOnSell()
                    .clickOnSell()
                    .enterStockQuantity("1")
                    .Toggle_Market()
                    .clickOrderType()
                    .clickTakeOn()
                    .xyCoordinates()
                   .enterActivationPrice("2")
                    .verifyTakeOn_errorMessage("Invalid Sell Take-Profit value. It must be higher than the current market price and within 200 % below the current market price")
                    .validActivationPrice("5")
                    .clickOnPlaceOrderBtn()
                   .clickOnConfirmPlaceOrderBtn()
                    .validateOnOrderConfirmation()
                    .clickOnViewActiveOrdersBtn();

            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "check_Function_of_TakenOn", "check_Function_of_TakenOn");
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Stop_Loss_Sell",
                    "Error on Verify_SaudiMarket_OrderPlacement: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
