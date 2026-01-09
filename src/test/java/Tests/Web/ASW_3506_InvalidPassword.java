package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_3506_InvalidPassword extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_3506_InvalidPassword() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_3506_InvalidPassword",scriptname);
			landingPage.clickUserAvatar();
			landingPage.clickSettingsButtton();
			settingsPage.clickSecurityButton();
//			securityPage.enterPasswords("Qwe123456","%$^&&^()*)","%$^&&^()*)");
//			securityPage.verifyErrorMessageOnPassword();
			securityPage.enterPasswords("Qwe123456", "%$^&&^()*)", "%$^&&^()*)");
			securityPage.clickChangePassword();
			securityPage.confirmChangePassword();
			securityPage.verifyIncorrectOldPasswordError();

			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_3506_InvalidPassword",
					"Error on ASW_3506_InvalidPassword: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}