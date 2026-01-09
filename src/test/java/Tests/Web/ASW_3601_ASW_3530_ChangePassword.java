package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_3601_ASW_3530_ChangePassword extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_3601_ASW_3530_ChangePassword() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_3601_ASW_3530_ChangePassword",scriptname);
			landingPage.clickUserAvatar();
			landingPage.clickSettingsButtton();
			settingsPage.clickSecurityButton();
			securityPage.enterPasswords("Zz123123","Zz123123","Zz123123");
			securityPage.clickChangePassword();
			securityPage.verifyConfirmMessageOnChangePassword();

			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_3601_ASW_3530_ChangePassword",
					"Error on ASW_3601_ASW_3530_ChangePassword: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}