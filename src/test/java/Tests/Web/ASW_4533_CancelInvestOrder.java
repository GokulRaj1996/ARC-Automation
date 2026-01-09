package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_4533_CancelInvestOrder extends BaseTestWeb {

	@Test(priority = 1)
	public void ASW_4533_CancelInvestOrder() {
		String scriptname = this.getClass().getName();
		try {
			//perftest user
			ReportManager.CreateResultFile("ASW_4533_CancelInvestOrder",scriptname);
			sideBarMenuPage.clickOrdersButton();
			orderPage.clickOnInvestmentFunds();
			orderPage.clickAndVerifyOnFirstInvestmentFunds();
			orderPage.verifyOrderDetailsInvestmentFunds();



			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_4533_CancelInvestOrder",
					"Error on ASW_4533_CancelInvestOrder: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}