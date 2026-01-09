package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_600_601_604_962_963_652_655_965_966_SuperApp_Web_CreateNewAlert extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_600_601_604_962_963_652_655_965_966_SuperApp_Web_CreateNewAlert() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_600_601_604_962_963_652_655_965_966_SuperApp_Web_CreateNewAlert",scriptname);
            sideBarMenuPage.clickAlertButton();
            alertViewFromSideMenuPage.clickCreateAlertButton();
            alertViewFromSideMenuPage.clickAddIconForGivenStock("1010");
            createAlertViewPage.validateCreateAlertPopup();
            createAlertViewPage.createAlert();
            driver.browser().navigateToURL(baseURL);
            sideBarMenuPage.clickAlertButton();
            alertViewFromSideMenuPage.clickActiveAlertTab("1010");
            driver.browser().navigateToURL(baseURL);
            sideBarMenuPage.clickAlertButton();
            alertViewFromSideMenuPage.editCreatedAlert("1010");
            createAlertViewPage.validateEditAlert();
            driver.browser().navigateToURL(baseURL);
            sideBarMenuPage.clickAlertButton();
            alertViewFromSideMenuPage.deleteCreatedAlert("1010");


            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_600_601_604_962_963_652_655_965_966_SuperApp_Web_CreateNewAlert",
                    "Error on ASW_600_601_604_962_963_652_655_965_966_SuperApp_Web_CreateNewAlert: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
