package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25424_Functionality_Taken_Sukuk extends BaseTest {

    Report.ReportManager ReportManager;
TradePadSaudiPage tradePadSaudiPage;
    @Test(description = "Check user is able to enter valid parameter in sell in tab for \"Stop Loss\" & \"")
    public void verifySaudiMarketOrderPlacement() {
        ReportManager = new ReportManager(driver);
        tradePadSaudiPage=new TradePadSaudiPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Regression_ASA_25424_Functionality_Taken_Sukuk", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSaudiTab();
            new SaudiMarketPage(driver).clickOnSukku();
            new MarketsPage(driver) .searchAndselect("5252").clickOnTrade();
           tradePadSaudiPage
                    .clickOnSell()
                    .enterStockQuantity("1")
                    .clickOrderType()
                    .clickTakeOn()
                    .xyCoordinates()
                    .enterActivationPrice("1")
                    .verifyTakeOn_errorMessage("Invalid Sell Take-Profit value. It must be higher than the current market price and within 200 % below the current market price")
                  // .verifyStoploss_errorMessage("Invalid Sell Stop-Loss value. It must be lower than the current market price and within 90% below the current market price")
                    .enterActivationPrice("400")
                    .clickOnPlaceOrderBtn();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Functionality_Taken_Sukuk", "Functionality_Taken_Sukuk");
            // TODO:As of now we commented Following Condition due to  when we are executing, all times its going to sell the order its  seems to empty order
                    /*.clickOnConfirmPlaceOrderBtn()
                    .validateOnOrderConfirmation();*/
            // .clickOnViewActiveOrdersBtn();
          //  ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Stop_Loss_Sell",
                    "Error on Verify_SaudiMarket_OrderPlacement: /n" + e.getMessage());
            e.printStackTrace();

        }
    }






}
