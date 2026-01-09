package Tests.Android.Sanity;

import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_12563_International_Brokerage;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_12563_International_Brokerage extends BaseTest {
	SuperAppLogin superapplogin;
	ReportManager ReportManager;
	
	ASA_12563_International_Brokerage international;

	@Test
	public void International_BrokerageTest() {

		superapplogin = new SuperAppLogin(driver);
		ReportManager = new ReportManager(driver);
		international = new ASA_12563_International_Brokerage(driver);
		 String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Verify_International_Brokerage",scriptname);
			// superapplogin.appLogin();;
			international.internationalBrok();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify_International_Brokerage",
					"Error on Verify_International_Brokerage: /n" + e.getMessage());
			e.printStackTrace();

		}
	}
}
