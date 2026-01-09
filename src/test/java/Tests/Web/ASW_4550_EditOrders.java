package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_4550_EditOrders extends BaseTestWeb {

	@Test(priority = 1)
	public void ASW_4550_EditOrders() {
		String scriptname = this.getClass().getName();
		try {
			//perftest user
			ReportManager.CreateResultFile("ASW_4550_EditOrders",scriptname);
			sideBarMenuPage.clickOrdersButton();
			orderPage.clickOnInvestmentFunds();
			orderPage.clickAndVerifyOnFirstInvestmentFunds();
			orderPage.verifyOrderDetailsInvestmentFunds();



			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_4550_EditOrders",
					"Error on ASW_4550_EditOrders: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}