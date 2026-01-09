package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_4103_ASW_2185_PortfolioSectionDashboard extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_4103_ASW_2185_PortfolioSectionDashboard() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_4103_ASW_2185_PortfolioSectionDashboard",scriptname);
landingPage.verifyPortfolioSectionInDashboard();
			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_4103_ASW_2185_PortfolioSectionDashboard",
					"Error on ASW_4103_ASW_2185_PortfolioSectionDashboard: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}