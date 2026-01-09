package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_807_International_TradPad_E2E extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_807_International_TradPad_E2E() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_807_International_TradPad_E2E",scriptname);
            landingPage.clickStockTab();
            stocksPage.selectInternationsStockFromStockView();

//            stocksPage.selectStockFromStockView("1010");
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_807_International_TradPad_E2E",
                    "Error on ASW_807_International_TradPad_E2E: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
