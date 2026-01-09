package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1044_SuperApp_CashTractionHistory extends BaseTestWeb {
    @Test(priority = 1)
    public void cashTractionHistory() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_1044_SuperApp_CashTractionHistory",scriptname);
            sideBarMenuPage.clickCashButton();
            cashPage.clickTransactions();
            cashPage.validateHistoryView();

            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_1044_SuperApp_CashTractionHistory",
                    "Error on ASW_1044_SuperApp_CashTractionHistory: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
