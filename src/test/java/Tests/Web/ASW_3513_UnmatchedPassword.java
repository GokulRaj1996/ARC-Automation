package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_3513_UnmatchedPassword extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_3513_UnmatchedPassword() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_3513_UnmatchedPassword",scriptname);
			landingPage.clickUserAvatar();
			landingPage.clickSettingsButtton();
			settingsPage.clickSecurityButton();
			securityPage.enterPasswords("Target@123","Qwe1234567","Qwe12345678");
			securityPage.clickChangePassword();
			securityPage.confirmChangePassword();
//			securityPage.verifyErrorMessageOnPassword();
			securityPage.verifyUnmatchedPasswordError();

			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_3513_UnmatchedPassword",
					"Error on ASW_3513_UnmatchedPassword: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}