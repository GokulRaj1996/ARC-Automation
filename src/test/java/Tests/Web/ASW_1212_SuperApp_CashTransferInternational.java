package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1212_SuperApp_CashTransferInternational extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_1212_SuperApp_CashTransferInternational() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_1212_SuperApp_CashTransferInternational",scriptname);
            sideBarMenuPage.clickCashButton();
            cashPage.cpmpleteInternationalTransfer();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_1212_SuperApp_CashTransferInternational",
                    "Error on ASW_1212_SuperApp_CashTransferInternational: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
