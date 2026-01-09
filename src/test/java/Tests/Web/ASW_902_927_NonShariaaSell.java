package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_902_927_NonShariaaSell extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_902_927_NonShariaaSell() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_902_927_NonShariaaSell",scriptname);
            sideBarMenuPage.clickTradeButton();

            tradePage.selectStockForSell("NCB");
//            tradePage.selectDifferntHoldingForSell();
            tradePage.validateNonShariaaErrorMessage();
            tradePage.setIncreaseQuanity();
            tradePage.confirmOrder();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_902_927_NonShariaaSell",
                    "Error on ASW_902_927_NonShariaaSell: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
