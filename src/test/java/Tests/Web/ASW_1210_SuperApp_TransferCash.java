package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1210_SuperApp_TransferCash extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_1130_SuperApp_CashTransaction() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_1130_SuperApp_CashTransaction",scriptname);
            sideBarMenuPage.clickCashButton();

            cashPage.completeAddCash();

            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_1130_SuperApp_CashTransaction",
                    "Error on ASW_1130_SuperApp_CashTransaction: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
