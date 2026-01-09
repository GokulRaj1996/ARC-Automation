package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_3515_withoutLowerUpperNumberPassword extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_3515_withoutLowerUpperNumberPassword() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_3515_withoutLowerUpperNumberPassword",scriptname);
			landingPage.clickUserAvatar();
			landingPage.clickSettingsButtton();
			settingsPage.clickSecurityButton();
			securityPage.enterPasswords("Target@123","$%^&*()","$%^&*()");
			securityPage.clickChangePassword();
			securityPage.confirmChangePassword();
			securityPage.verifySpecialCharToastError();
//			securityPage.verifyErrorMessageOnPassword();

			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_3515_withoutLowerUpperNumberPassword",
					"Error on ASW_3515_withoutLowerUpperNumberPassword: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}