package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_624_4569_ToVerifyUserCanModifyTheAlertsField extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_624_4569_ToVerifyUserCanModifyTheAlertsField() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_624_4569_ToVerifyUserCanModifyTheAlertsField",scriptname);
            sideBarMenuPage.clickAlertButton();
            alertViewFromSideMenuPage.editCreatedAlert("RIBL");
//            alertViewFromSideMenuPage.cancel();
//            alertViewFromSideMenuPage.editCreatedAlert("RIBL");
            alertViewFromSideMenuPage.modifyAlert();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_624_4569_ToVerifyUserCanModifyTheAlertsField",
                    "Error on ASW_624_4569_ToVerifyUserCanModifyTheAlertsField: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}