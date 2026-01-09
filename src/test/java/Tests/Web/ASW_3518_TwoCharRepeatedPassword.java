package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_3518_TwoCharRepeatedPassword extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_3518_TwoCharRepeatedPassword() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_3518_TwoCharRepeatedPassword",scriptname);
			landingPage.clickUserAvatar();
			landingPage.clickSettingsButtton();
			settingsPage.clickSecurityButton();
			securityPage.enterPasswords("Target@123","Qwewe11234567","Qwewe11234567");
			securityPage.clickChangePassword();
			securityPage.verifyErrorMessageOnPassword();

			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_3518_TwoCharRepeatedPassword",
					"Error on ASW_3518_TwoCharRepeatedPassword: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}