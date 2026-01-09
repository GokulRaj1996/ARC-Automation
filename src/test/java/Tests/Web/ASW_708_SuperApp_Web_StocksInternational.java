package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_708_SuperApp_Web_StocksInternational extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_708_SuperApp_Web_StocksInternational() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_708_SuperApp_Web_StocksInternational",scriptname);
            landingPage.clickStockTab();
            stocksPage.selectInternationsStockFromStockView();

//            stocksPage.selectStockFromStockView("1010");
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_708_SuperApp_Web_StocksInternational",
                    "Error on ASW_708_SuperApp_Web_StocksInternational: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
