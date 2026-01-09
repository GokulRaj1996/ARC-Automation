package Tests.IOS.SuperApp.SuperAppOutDatedTCs;

import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_9997_Settings_Change_Password_IOS;
import Pages.Superapp.IOS.SuperAppLoginIOS;
import Report.ReportManager;
import Tests.BaseTest;

public class IOS_ASA_9997_Settings_Change_Password_IOS extends BaseTest {

	
	ASA_9997_Settings_Change_Password_IOS changePassword;
	SuperAppLoginIOS superapploginIOS;
	@Test(priority = 1)
	public void VerifyTradeableRights() {
		changePassword = new ASA_9997_Settings_Change_Password_IOS(driver);
		superapploginIOS = new SuperAppLoginIOS(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Verify_ChangePassword",scriptname);
			changePassword.changePassword();
			ReportManager.TestCaseExecutiveSummary();
//			ReportManager.CreateResultFile("superAppLogin");
//			superapploginIOS.appLogin("bestauto01","AAb123123");
//			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify_ChangePassword",
					"Error on Verify_ChangePassword: /n" + e.getMessage());
			e.printStackTrace();

		}
	}

}
