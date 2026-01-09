package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_601_ToVerifyAllTheActiveAlertsShowingWhenUserClickingOnActiveAlertTab extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_601_ToVerifyAllTheActiveAlertsShowingWhenUserClickingOnActiveAlertTab() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_601_ToVerifyAllTheActiveAlertsShowingWhenUserClickingOnActiveAlertTab",scriptname);

            sideBarMenuPage.clickAlertButton();
            if(alertViewFromSideMenuPage.isAlertVisible("1010")){
                alertViewFromSideMenuPage.clickCreateAlertButton();
                alertViewFromSideMenuPage.clickAddIconForGivenStock("1010");
                createAlertViewPage.validateCreateAlertPopup();
                createAlertViewPage.createAlert();
                driver.browser().navigateToURL(baseURL);
            }
            alertViewFromSideMenuPage.clickActiveAlertTab("1010");
            BaseTest.executionStatus = "Success";

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_601_ToVerifyAllTheActiveAlertsShowingWhenUserClickingOnActiveAlertTab",
                    "Error on ASW_601_ToVerifyAllTheActiveAlertsShowingWhenUserClickingOnActiveAlertTab: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}