package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_623_ToVerifyUserCanEditTheActiveAlert extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_623_ToVerifyUserCanEditTheActiveAlert() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_623_ToVerifyUserCanEditTheActiveAlert",scriptname);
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
			alertViewFromSideMenuPage.editCreatedAlert("RIBL");
			alertViewFromSideMenuPage.validateStockDetails();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_623_ToVerifyUserCanEditTheActiveAlert",
					"Error on ASW_623_ToVerifyUserCanEditTheActiveAlert: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}