package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_604_ToVerifyActionMenuOfAlert
		extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_604_ToVerifyActionMenuOfAlert() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_604_ToVerifyActionMenuOfAlert",scriptname);
			sideBarMenuPage.handleKycPopup();
			sideBarMenuPage.clickAlertButton();
			if(alertViewFromSideMenuPage.isAlertVisible("RIBL")){
				alertViewFromSideMenuPage.clickCreateAlertButton();
				alertViewFromSideMenuPage.clickAddIconForGivenStock("1010");
				createAlertViewPage.validateCreateAlertPopup();
				createAlertViewPage.createAlert();
				driver.browser().navigateToURL(baseURL);
				sideBarMenuPage.clickAlertButton();
			}

			alertViewFromSideMenuPage.editCreatedAlert("1010");

			alertViewFromSideMenuPage.clickDeleteAlertButton();
			alertViewFromSideMenuPage.deleteCreatedAlert("RIBL");

			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_604_ToVerifyActionMenuOfAlert",
					"Error on ASW_604_ToVerifyActionMenuOfAlert: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}