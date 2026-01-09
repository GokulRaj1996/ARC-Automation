package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.Survey;
import Pages.Superapp.Android.TradePadInternational;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.TopBar;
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
            ReportManager.CreateResultFile("Android_ASA_17647_Buy_Limit_international_Order", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver)
                    .clickOnTradeBtn("Global");
            new MarketsPage(driver)
                    .searchAndselect("AAPL")
                    .enterStockQuantity1("1")
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn();
            new TradePadInternational(driver)
                    .clickOnViewActiveOrdersBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Buy_Limit_international_Order",
                    "Buy_Limit_international_Order");
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Buy Limit international Order",
                    "Error on Verify Buy Limit international Order: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
