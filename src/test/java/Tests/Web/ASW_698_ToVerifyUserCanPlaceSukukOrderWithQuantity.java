package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_698_ToVerifyUserCanPlaceSukukOrderWithQuantity extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_698_ToVerifyUserCanPlaceSukukOrderWithQuantity() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_698_ToVerifyUserCanPlaceSukukOrderWithQuantity",scriptname);
            landingPage.clickStockTab();
            stocksPage.VerifyNationalAmountInSukukStock();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_698_ToVerifyUserCanPlaceSukukOrderWithQuantity",
                    "Error on ASW_698_ToVerifyUserCanPlaceSukukOrderWithQuantity: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
