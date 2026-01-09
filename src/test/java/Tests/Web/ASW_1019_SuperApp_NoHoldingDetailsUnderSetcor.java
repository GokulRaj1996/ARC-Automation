package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1019_SuperApp_NoHoldingDetailsUnderSetcor extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_1019_SuperApp_NoHoldingDetailsUnderSetcor() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_1019_SuperApp_NoHoldingDetailsUnderSetcor",scriptname);
            landingPage.clickStocksTab();
//            stocksPage.selectSaudiFromStockView();
            stocksPage.clickSectorStock("Transportation Index");

            stockSectorPage.selectFirstStock();
            stockSectorPage.validateNoHoldingDetails();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_1019_SuperApp_NoHoldingDetailsUnderSetcor",
                    "Error on ASW_1019_SuperApp_NoHoldingDetailsUnderSetcor: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
