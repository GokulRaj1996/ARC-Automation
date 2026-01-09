package Tests.Android.NewSanity;


import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17523_IB_BuyOrder_InsufficientFund extends BaseTest {

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    //  ASA_16383_IB_BuySell_LimitOrder verifyIBBuySellLimitOrder;

    @Test(priority = 1)
    public void verifyIBBuySellMarketOrder() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Regression_Android_ASA_17523Verify_BuyOrder_InsufficientFund", scriptname);
            new Footer(driver)
                    .clickOnMarkets();
            ReportManager.clickSkip();
            new MarketsPage(driver)
                    .clickOnInternationalTab();
                    //.clickOnIBRefreshButton();
            new MarketsPage(driver).searchAndselect("AAPL")
                    .clickOnTrade()
                  //  .ClickOnBuy();
                 //   .clickOnBuyStockBtn();
                    .enterStockQuantity1("1")
                    .enterStockPrice("210")//.clickOnQtyPlusBtn()
                    .verifyBuyErrorMessage("Insufficient cash: Estimated amount greater than buying power");
            BaseTest.executionStatus="Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_ErrorMessage_IB_BuySell_MarketOrder_InsufficientFund",
                    "Error on Verify_ErrorMessage_IB_BuySell_MarketOrder_InsufficientFund: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}
