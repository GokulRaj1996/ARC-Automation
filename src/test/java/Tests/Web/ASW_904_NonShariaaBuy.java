package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_904_NonShariaaBuy extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_904_NonShariaaBuy() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_904_NonShariaaBuy",scriptname);
            sideBarMenuPage.clickTradeButton();

            tradePage.selectStockForBuy("NCB");
            tradePage.validateErrorToast();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_904_NonShariaaBuy",
                    "Error on ASW_904_NonShariaaBuy: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
