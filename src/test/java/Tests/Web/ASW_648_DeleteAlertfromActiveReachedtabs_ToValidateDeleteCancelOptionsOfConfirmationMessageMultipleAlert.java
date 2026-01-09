package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_648_DeleteAlertfromActiveReachedtabs_ToValidateDeleteCancelOptionsOfConfirmationMessageMultipleAlert extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_648_DeleteAlertfromActiveReachedtabs_ToValidateDeleteCancelOptionsOfConfirmationMessageMultipleAlert() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_648_DeleteAlertfromActiveReachedtabs_ToValidateDeleteCancelOptionsOfConfirmationMessageMultipleAlert",scriptname);
			sideBarMenuPage.clickAlertButton();
			alertViewFromSideMenuPage.clickOnActiveButton();
			alertViewFromSideMenuPage.clickEditAlertButton();
			alertViewFromSideMenuPage.clickOnReachedButton();
			alertViewFromSideMenuPage.clickEditAlertButton();
			alertViewFromSideMenuPage.clickDeleteAlertButton();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_648_DeleteAlertfromActiveReachedtabs_ToValidateDeleteCancelOptionsOfConfirmationMessageMultipleAlert",
					"Error on ASW_947_ToVerifyCreatingAAlertEndToEndScenario: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}