package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_4103_ASW_2001_2002_2006_MarketDepthSectionOnDashboard extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_4103_ASW_2001_2002_2006_MarketDepthSectionOnDashboard() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_4103_ASW_2001_2002_2006_MarketDepthSectionOnDashboard",scriptname);
			Thread.sleep(5000);

			landingPage.verifyMarketDepthSectionByPrice();
			landingPage.verifyMarketDepthSectionByOrder();
			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_4103_ASW_2001_2002_2006_MarketDepthSectionOnDashboard",
					"Error on ASW_4103_ASW_2001_2002_2006_MarketDepthSectionOnDashboard: /n" + e.getMessage());
			e.printStackTrace();
			BaseTest.executionStatus = "Failed";

		}
	}
}