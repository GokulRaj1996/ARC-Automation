package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_4103_ASW_2222_2224_2225_2227_DashboardLandingScreenVerification extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_4103_ASW_2222_2224_2225_2227_DashboardLandingScreenVerification() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_4103_ASW_2222_2224_2225_2227_DashboardLandingScreenVerification",scriptname);
			landingPage.verifySectionsInDashboard();
			landingPage.verifyWatchlistInDashboard();
			landingPage.verifyMarketDepthByPrice();
			landingPage.verifyLatestTransactions();

			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_4103_ASW_2222_2224_2225_2227_DashboardLandingScreenVerification",
					"Error on ASW_4103_ASW_2222_2224_2225_2227_DashboardLandingScreenVerification: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}