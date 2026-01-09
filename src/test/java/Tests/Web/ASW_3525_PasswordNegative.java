package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_3525_PasswordNegative extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_3525_PasswordNegative() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_3525_PasswordNegative",scriptname);
			landingPage.clickUserAvatar();
			landingPage.clickSettingsButtton();
			settingsPage.clickSecurityButton();
			securityPage.enterPasswords("Target@12","Target@123","Target@123");
			securityPage.clickChangePassword();
			securityPage.confirmChangePassword();
			securityPage.verifyConfirmMessageOnChangePassword();

			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_3525_PasswordNegative",
					"Error on ASW_3525_PasswordNegative: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}