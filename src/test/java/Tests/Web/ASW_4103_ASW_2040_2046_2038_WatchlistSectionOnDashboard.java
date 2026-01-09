package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_4103_ASW_2040_2046_2038_WatchlistSectionOnDashboard extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_4103_ASW_2040_2046_2038_WatchlistSectionOnDashboard() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_4103_ASW_2040_2046_2038_WatchlistSectionOnDashboard",scriptname);
landingPage.verifyWatchlistSection();
			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_4103_ASW_2040_2046_2038_WatchlistSectionOnDashboard",
					"Error on ASW_4103_ASW_2040_2046_2038_WatchlistSectionOnDashboard: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}