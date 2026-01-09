package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_611_631_NoAlert extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_611_631_NoAlert() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_611_631_NoAlert",scriptname);
            sideBarMenuPage.clickAlertButton();
//            alertViewFromSideMenuPage.noAlertmsg();

            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_611_631_NoAlert",
                    "Error on ASW_611_631_NoAlert: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}