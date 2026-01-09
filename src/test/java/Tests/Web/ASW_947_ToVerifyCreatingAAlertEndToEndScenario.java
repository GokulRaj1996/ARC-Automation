package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_947_ToVerifyCreatingAAlertEndToEndScenario extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_947_ToVerifyCreatingAAlertEndToEndScenario() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_947_ToVerifyCreatingAAlertEndToEndScenario",scriptname);
			sideBarMenuPage.clickAlertButton();
			alertViewFromSideMenuPage.clickCreateAlertButton();
			alertViewFromSideMenuPage.addNewAlert();
//			alertViewFromSideMenuPage.validateStockList();
			alertViewFromSideMenuPage.validateModesForAlertNotification();
			alertViewFromSideMenuPage.selectMode();
			alertViewFromSideMenuPage.disabledCreateAlert();
			alertViewFromSideMenuPage.clickAlertType();
			alertViewFromSideMenuPage.clickMultipleAlertType();
			alertViewFromSideMenuPage.disabledCreateAlert();
			alertViewFromSideMenuPage.validateConditions();
			alertViewFromSideMenuPage.clickMultipleConditions();
			alertViewFromSideMenuPage.value();

			alertViewFromSideMenuPage.daysValidity();
//			alertViewFromSideMenuPage.previousDay();
			alertViewFromSideMenuPage.clickCreateAlertButton();
//						alertViewFromSideMenuPage.specifyValidityDate();
//			alertViewFromSideMenuPage.disabledCreateAlert();
//			alertViewFromSideMenuPage.cancel();
//			alertViewFromSideMenuPage.createAlertFinal();


			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_947_ToVerifyCreatingAAlertEndToEndScenario",
					"Error on ASW_947_ToVerifyCreatingAAlertEndToEndScenario: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}
