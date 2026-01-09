package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TopBar;
import Pages.Superapp.Android.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29161_Traders_LB_Place_Buy_Market_Order extends BaseTest {


    ReportManager ReportManager;
    TradePadSaudiPage TradePadeSaudiPage;
    String scriptname = this.getClass().getSimpleName();

    @Test(description = "Saudi Market||To verify Place Buy Market Order Functionality || Android")
    public void verifyBuyMarketOrderFunctionality() {
        try {

            ReportManager = new ReportManager(driver);
            TradePadeSaudiPage = new TradePadSaudiPage(driver);
            ReportManager.CreateResultFile("Android_ASA_29161_To_validate_functionality_of_Sell_Order", scriptname);
            new TopBar(driver).checkAndEnableLiteMode()
                    .selectProductTraderOption("saudi market");
            new MarketsPage(driver)
                    .searchAndClickOnStockTrader("1020", "0")
                    .clickOnBuyBtnTrader();
            TradePadeSaudiPage.enterStockQuantity("1")
                    .selectMarketPrice()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn()
                    .validateOnOrderConfirmation()
                    .clickOnViewActiveOrdersBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "To_validate_functionality_of_Buy_Order", "To_validate_functionality_of_Buy_Order");
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To_validate_functionality_of_Buy_Order", "Error on validate_functionality_of_Buy_Order /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
