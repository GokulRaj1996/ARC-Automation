package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TopBar;
import Pages.Superapp.Android.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29152_Traders_LB_Sell_Market_Order_Market_Window extends BaseTest {
    ReportManager ReportManager;
TradePadSaudiPage TradePadSaudiPage;
    String scriptname = this.getClass().getSimpleName();

    @Test(description = "Saudi Market||To verify Place Buy Market Order Functionality || Android")
    public void verifySellMarketOrderMarketWindowsFunctionality() {
        try {
            TradePadSaudiPage=new TradePadSaudiPage(driver);
            ReportManager = new ReportManager(driver);
            ReportManager.CreateResultFile("Android_ASA_29152_o_validate_functionality_of_Sell_Order", scriptname);
            new TopBar(driver).checkAndEnableLiteMode()
                    .selectProductTraderOption("saudi market");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).searchAndClickOnStockTrader("1120", "0")
                    .clickOnSellStockBtnTrader();
           TradePadSaudiPage.enterStockQuantity("1")
                    .selectMarketPrice()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn();
//                    .validateOnOrderConfirmation()
//                    .clickOnViewActiveOrdersBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "To_validate_functionality_of_Sell_Order", "To_validate_functionality_of_Sell_Order");
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To_validate_functionality_of_Sell_Order", "Error on validate_functionality_of_Sell_Order /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
