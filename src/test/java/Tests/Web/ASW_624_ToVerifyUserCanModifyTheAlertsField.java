package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_624_ToVerifyUserCanModifyTheAlertsField extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_624_ToVerifyUserCanModifyTheAlertsField() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_624_ToVerifyUserCanModifyTheAlertsField",scriptname);
            sideBarMenuPage.clickAlertButton();
            if(alertViewFromSideMenuPage.isAlertVisible("RIBL")){
                alertViewFromSideMenuPage.clickCreateAlertButton();
                alertViewFromSideMenuPage.clickAddIconForGivenStock("1010");
                createAlertViewPage.validateCreateAlertPopup();
                createAlertViewPage.createAlert();
                driver.browser().navigateToURL(baseURL);
                sideBarMenuPage.clickAlertButton();
            }
            alertViewFromSideMenuPage.editCreatedAlert("RIBL");
//            alertViewFromSideMenuPage.cancel();
//            alertViewFromSideMenuPage.editCreatedAlert("RIBL");
            alertViewFromSideMenuPage.modifyAlert();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_624_ToVerifyUserCanModifyTheAlertsField",
                    "Error on ASW_624_ToVerifyUserCanModifyTheAlertsField: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}