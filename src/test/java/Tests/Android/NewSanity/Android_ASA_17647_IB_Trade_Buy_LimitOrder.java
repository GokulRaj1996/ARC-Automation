package Tests.Android.NewSanity;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TradePadInternational;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17647_IB_Trade_Buy_LimitOrder extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "buyIBLimitOrder", groups = {"regression"})
    public void buyIBLimitOrder() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("Buy_Limit_international_Order", scriptname);
            new Footer(driver)
                    .clickOnTradeBtn("Global");
            new MarketsPage(driver)
                    .searchAndselect("AAPL")
                    //.clickOnTrade()
                    //.ClickOnBuy()
                    .enterStockQuantity1("1")
                   // .selectLimitIB()
                    . enterStockPrice("220")
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn();

            /*new TradePadInternational(driver).clickOnQtyPlusBtn()
                    .enterStockPrice("189")
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn();
            new Survey(driver).closeSurvey();*/
            new TradePadInternational(driver)
                    .clickOnViewActiveOrdersBtn();
            BaseTest.executionStatus = "Success";
           // new TopBar(driver).clickOnBackTradeBtn();
           // new Footer(driver).clickOnHome();
            //ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Buy Limit international Order",
                    "Error on Verify Buy Limit international Order: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
