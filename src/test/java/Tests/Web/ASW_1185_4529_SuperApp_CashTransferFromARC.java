package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1185_4529_SuperApp_CashTransferFromARC extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_1185_4529_SuperApp_CashTransferFromARC() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_1185_4529_SuperApp_CashTransferFromARC",scriptname);
            sideBarMenuPage.clickCashButton();

            cashPage.cpmpleteInternalTransfer();

            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_1185_4529_SuperApp_CashTransferFromARC",
                    "Error on ASW_1185_4529_SuperApp_CashTransferFromARC: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
