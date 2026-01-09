package Tests.Android.Sanity;

import org.testng.annotations.Test;


import Pages.Superapp.SanityPages.ASA_12564_International_Brokerage;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_12564_Verify_The_Functionality_Of_Portfolio_From_Side_Menu extends BaseTest {
	SuperAppLogin superapplogin;

	ASA_12564_International_Brokerage international_Functionality;
	ReportManager ReportManager;
	

	@Test
	public void International_BrokerageTest() {

		
		superapplogin = new SuperAppLogin(driver);
		ReportManager = new ReportManager(driver);
		international_Functionality=new ASA_12564_International_Brokerage(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Verify_International_Brokerage",scriptname);
			//superapplogin.appLogin();;
			international_Functionality.international_Functionality();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify_The_Functionality_Of_Portfolio_From_Side_Menu",
					"Error on Verify_International_Brokerage: /n" + e.getMessage());
			e.printStackTrace();

		}
	}
}
