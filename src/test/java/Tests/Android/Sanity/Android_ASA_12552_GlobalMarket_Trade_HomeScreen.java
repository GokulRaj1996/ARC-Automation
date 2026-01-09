package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_12552_GlobalMarket_Trade_HomeScreen;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

import org.testng.annotations.Test;

public class Android_ASA_12552_GlobalMarket_Trade_HomeScreen extends BaseTest {

	SuperAppLogin superapplogin;
	ReportManager ReportManager;
	
	ASA_12552_GlobalMarket_Trade_HomeScreen verifyGlobalMarket;
	
	@Test(priority = 1)
	public void verifyGlobalMarket() {
		superapplogin = new SuperAppLogin(driver);
		ReportManager = new ReportManager(driver);
		verifyGlobalMarket = new ASA_12552_GlobalMarket_Trade_HomeScreen(driver);
		  String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Verify_Global_Market_Trade",scriptname);
			verifyGlobalMarket.verifyGlobalMarket();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify_Global_Market_Trade",
					"Error on Verify_Global_Market_Trade: /n" + e.getMessage());
			e.printStackTrace();

		}
	}

}
