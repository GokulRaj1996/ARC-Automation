package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1086_SuperApp_Saudi_Details_SUKUC extends BaseTestWeb {
    @Test(priority = 1)
    public void validateConditionalOrderView() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_1086_SuperApp_Saudi_Details_SUKUC",scriptname);
            landingPage.clickStocksTab();
            stocksPage.selectSaudiFromStockView();
            stocksPage.selectSUKUCStock();

            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_1086_SuperApp_Saudi_Details_SUKUC",
                    "Error on ASW_1086_SuperApp_Saudi_Details_SUKUC: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
