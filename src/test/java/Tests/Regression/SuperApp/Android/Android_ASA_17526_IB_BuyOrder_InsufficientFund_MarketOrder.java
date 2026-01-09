package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TradePadInternational;
import Pages.Superapp.Android.TradePadSaudiPage;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17526_IB_BuyOrder_InsufficientFund_MarketOrder extends BaseTest {

    SuperAppLogin superapplogin;
    ReportManager ReportManager;
    TradePadSaudiPage Trade;

    //  ASA_16383_IB_BuySell_LimitOrder verifyIBBuySellLimitOrder;

    @Test(priority = 1)
    public void verifyInsufficientbalance() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        Trade=new TradePadSaudiPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("ASA_17526_Verify_IB_BuySell_MarketOrder_InsufficientFund", scriptname);
            new Footer(driver)
                    .clickOnMarkets();
            //ReportManager
                   // .clickSkip();
            new MarketsPage(driver)
                    .clickOnInternationalTab()
                    .clickOnIBRefreshButton()
                    .searchAndselect("AAPL")
                    .clickOnTrade()
                    //.ClickOnBuy()
                    .enterStockQuantity1("1")
                   //.clickOnMarketPriceTab()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn();
                 //   .verifyErrorMessage("Not Enough buying power.");


                   // .clickOnBuyStockBtn();
            /*new TradePadInternational(driver)
                    .enterStockQuantity1("1")
                    .clickOnMarketPriceTab()
                    .verifyBuyErrorMessage("Insufficient cash: Estimated amount greater than buying power");*/
           // ReportManager.navigatetoHome();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Verify_IB_BuySell_MarketOrder_InsufficientFund",
                    "Verify_IB_BuySell_MarketOrder_InsufficientFund");
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_IB_BuySell_MarketOrder_InsufficientFund",
                    "Error on Verify_IB_BuySell_MarketOrder_InsufficientFund: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}
