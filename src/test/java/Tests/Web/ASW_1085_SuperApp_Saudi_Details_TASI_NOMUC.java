package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1085_SuperApp_Saudi_Details_TASI_NOMUC extends BaseTestWeb {
    @Test(priority = 1)
    public void validateTASiNOMUCView() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_1085_SuperApp_Saudi_Details_TASI_NOMUC",scriptname);
            landingPage.clickStocksTab();
            stocksPage.selectSaudiFromStockView();
            stocksPage.selectStockTypeSaudi("TASI");
            stocksPage.selectStockTypeSaudi("NOMUC");

            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_1085_SuperApp_Saudi_Details_TASI_NOMUC",
                    "Error on ASW_1085_SuperApp_Saudi_Details_TASI_NOMUC: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
