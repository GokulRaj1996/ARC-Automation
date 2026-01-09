package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_10324_Verify_New_Alert_Functinality;
import Pages.Superapp.IOS.SuperAppLogin;
import org.testng.annotations.Test;

import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_16344_Verify_New_Alert_Functinality extends BaseTest {

	SuperAppLogin superapplogin;
	ASA_10324_Verify_New_Alert_Functinality verifybasketfunctionality;
	ReportManager ReportManager;
	@Test(priority = 1)
	public void VerifyAlertsFunctionality() {
		superapplogin = new SuperAppLogin(driver);
		verifybasketfunctionality = new ASA_10324_Verify_New_Alert_Functinality(driver);
		ReportManager = new ReportManager(driver);

		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Verify_New_Alert_Functinality",scriptname);
			verifybasketfunctionality.VerifyAletrts();;

			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify_New_Alert_Functinality",
					"Error on Verify_Basket_Functionality: /n" + e.getMessage());
			e.printStackTrace();

		}
	}

}
