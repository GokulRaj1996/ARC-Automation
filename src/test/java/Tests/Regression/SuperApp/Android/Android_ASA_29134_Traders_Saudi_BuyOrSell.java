package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TopBar;
import Pages.Superapp.Android.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29134_Traders_Saudi_BuyOrSell extends BaseTest {
    ReportManager ReportManager;
    TradePadSaudiPage TradePadSaudiPage;
    @Test
    public void verify_TradersMode_SaudiMarket_Buy_Sell_OrderPlacement() {
        ReportManager = new ReportManager(driver);
        TradePadSaudiPage=new TradePadSaudiPage(driver);

        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Regression_Android_ASA_29134_verify_TradersMode_SaudiMarket_Buy_Sell_OrderPlacement", scriptname);
            new TopBar(driver).checkAndEnableLiteMode()
                    .selectProductTraderOption("saudi market");
            new MarketsPage(driver)
                    .searchAndClickOnStockTrader("1020", "0")
                    .clickOnBuyBtnTrader();
            TradePadSaudiPage.enterStockQuantity("1")
                    .enterLimitPrice()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn()
                    .validateOnOrderConfirmation()
                    .clickOnViewActiveOrdersBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify_TradersMode_SaudiMarket_Buy_Sell_OrderPlacement",
                    "Error on verify_TradersMode_SaudiMarket_Buy_Sell_OrderPlacement: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
