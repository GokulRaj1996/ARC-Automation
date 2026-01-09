package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_630_ViewPastAlerts_ToValidateEachPastAlertInListShouldDisplayRelevantDetails extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_630_ViewPastAlerts_ToValidateEachPastAlertInListShouldDisplayRelevantDetails() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_630_ViewPastAlerts_ToValidateEachPastAlertInListShouldDisplayRelevantDetails",scriptname);
            sideBarMenuPage.clickAlertButton();
            alertViewFromSideMenuPage.clickOnReachedButton();
            alertViewFromSideMenuPage.validateStockDetails();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_630_ViewPastAlerts_ToValidateEachPastAlertInListShouldDisplayRelevantDetails",
                    "Error on ASW_630_ViewPastAlerts_ToValidateEachPastAlertInListShouldDisplayRelevantDetails: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
