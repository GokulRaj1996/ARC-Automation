package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_4103_ASW_2092_2097_2099_2124_2132_2103_GlobalSearch extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_4103_ASW_2092_2097_2099_2124_2132_2103_GlobalSearch() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_4103_ASW_2092_2097_2099_2124_2132_2103_GlobalSearch",scriptname);
landingPage.verifyMarketDepthByPrice();
landingPage.verifyMarketDepthSectionByOrder();
			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_4103_ASW_2092_2097_2099_2124_2132_2103_GlobalSearch",
					"Error on ASW_4103_ASW_2092_2097_2099_2124_2132_2103_GlobalSearch: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}