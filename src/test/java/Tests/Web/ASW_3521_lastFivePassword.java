package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_3521_lastFivePassword extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_3521_lastFivePassword() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_3521_lastFivePassword",scriptname);
			landingPage.clickUserAvatar();
			landingPage.clickSettingsButtton();
			settingsPage.clickSecurityButton();
			securityPage.enterPasswords("Target@12","Target@123","Target@123");
			securityPage.clickChangePassword();
//			securityPage.verifyErrorMessageOnPassword();
			securityPage.confirmChangePassword();
			securityPage.verifyLastFivePasswordToastError();

			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_3521_lastFivePassword",
					"Error on ASW_3521_lastFivePassword: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}