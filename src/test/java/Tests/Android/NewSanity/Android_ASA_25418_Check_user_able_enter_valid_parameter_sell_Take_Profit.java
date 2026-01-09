package Tests.Android.NewSanity;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TradePadSaudiPage;
import Pages.Superapp.SanityPages.ASA_16413_SaudiMarket_OrderPlacement;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25418_Check_user_able_enter_valid_parameter_sell_Take_Profit extends BaseTest {

    Report.ReportManager ReportManager;

    ASA_16413_SaudiMarket_OrderPlacement verifySaudiMarketOrderPlacement;

    @Test(description = "Check user is able to enter valid parameter in sell in tab for \"Stop Loss\" & \"")
    public void verifySaudiMarketOrderPlacement() {
        ReportManager = new ReportManager(driver);
        verifySaudiMarketOrderPlacement = new ASA_16413_SaudiMarket_OrderPlacement(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Taken_on_Sell", scriptname);
            new Footer(driver).clickOnMarkets();
            ReportManager.clickSkip();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndselect("1020").clickOnTrade();

            new TradePadSaudiPage(driver)
                    .clickOnSell()
                    .enterStockQuantity("1")
                    .Toggle_Market()
                    .clickOrderType()
                    .clickTakeOn()
                    .xyCoordinates()
                    .enterActivationPrice("4")
                    .verifyTakeOn_errorMessage("Invalid Sell Take-Profit value. It must be higher than the current market price and within 200 % below the current market price")
                    .validActivationPrice("24")
                    .clickOnPlaceOrderBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Verify_Stop_Loss_Sell", "Verify_Stop_Loss_Sell");
            // TODO:As of now we commented Following Condition due to  when we are executing, all times its going to sell the order its  seems to empty order
            //.clickOnConfirmPlaceOrderBtn()
            // .validateOnOrderConfirmation();
            // .clickOnViewActiveOrdersBtn();
            // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Stop_Loss_Sell",
                    "Error on Verify_SaudiMarket_OrderPlacement: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}
