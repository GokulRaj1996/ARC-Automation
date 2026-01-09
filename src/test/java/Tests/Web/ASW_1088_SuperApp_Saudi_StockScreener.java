package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1088_SuperApp_Saudi_StockScreener extends BaseTestWeb {
    @Test(priority = 1)
    public void validateConditionalOrderView() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_1088_SuperApp_Saudi_StockScreener",scriptname);
            landingPage.clickStocksScreenerTab();
            stockScreenerPage.validateSectorElement();

            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_1088_SuperApp_Saudi_StockScreener",
                    "Error on ASW_1088_SuperApp_Saudi_StockScreener: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
