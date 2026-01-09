package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_3514_LessThanSixCharPassword extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_3514_LessThanSixCharPassword() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_3514_LessThanSixCharPassword",scriptname);
			landingPage.clickUserAvatar();
			landingPage.clickSettingsButtton();
			settingsPage.clickSecurityButton();
			securityPage.enterPasswords("Target@123","Qwe","Qwe");
//			securityPage.verifyErrorMessageOnPassword();
			securityPage.clickChangePassword();
			securityPage.confirmChangePassword();
			securityPage.verifyPasswordRequiredError();

			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_3514_LessThanSixCharPassword",
					"Error on ASW_3514_LessThanSixCharPassword: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}