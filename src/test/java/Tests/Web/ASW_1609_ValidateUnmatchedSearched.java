package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1609_ValidateUnmatchedSearched extends BaseTestWeb {

	@Test(priority = 1)
	public void ASW_1609_ValidateUnmatchedSearched() {
		String scriptname = this.getClass().getName();
		try {
			//perftest user
			ReportManager.CreateResultFile("ASW_1609_ValidateUnmatchedSearched",scriptname);
			landingPage.verifySearchForNoOrders();



			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_1609_ValidateUnmatchedSearched",
					"Error on ASW_1609_ValidateUnmatchedSearched: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}