package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_4857_SuperApp_Web_Reports extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_4857_SuperApp_Web_Reports() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_4857_SuperApp_Web_Reports",scriptname);
            landingPage.clickReportsTab();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_4857_SuperApp_Web_Reports",
                    "Error on ASW_4857_SuperApp_Web_Reports: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
