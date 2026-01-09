package Tests.IOS.SuperApp.SuperAppOutDatedTCs;

import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_16991_Verify_New_Alert_FunctinalityIOS;
import Report.ReportManager;
import Tests.BaseTest;

public class IOS_ASA_16991_Verify_New_Alerts_IOS extends BaseTest {

	
	ASA_16991_Verify_New_Alert_FunctinalityIOS verifyAlerts;

	@Test(priority = 1)
	public void Verify_Divident_list() {
		verifyAlerts = new ASA_16991_Verify_New_Alert_FunctinalityIOS(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("VerifyAlerts",scriptname);
			verifyAlerts.VerifyAletrts();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "VerifyAlerts",
					"Error on VerifyAlerts: /n" + e.getMessage());
			e.printStackTrace();

		}

	}

}
