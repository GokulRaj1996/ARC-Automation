package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_4552_SearchOrder extends BaseTestWeb {

	@Test(priority = 1)
	public void ASW_4552_SearchOrder() {
		String scriptname = this.getClass().getName();
		try {
			//perftest user
			ReportManager.CreateResultFile("ASW_4552_SearchOrder",scriptname);
			sideBarMenuPage.clickOrdersButton();
			orderPage.clickOnInvestmentFunds();
			orderPage.clickAndVerifyOnFirstInvestmentFunds();
			orderPage.verifyOrderDetailsInvestmentFunds();



			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_4552_SearchOrder",
					"Error on ASW_4552_SearchOrder: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}