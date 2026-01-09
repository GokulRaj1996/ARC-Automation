package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_4557_AddingNewCardNegative extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_4557_AddingNewCardNegative() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_4557_AddingNewCardNegative",scriptname);
			sideBarMenuPage.clickOrdersButton();
			orderPage.validateOrderList();
			orderPage.verifyOrderDetails();

			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_4557_AddingNewCardNegative",
					"Error on ASW_4557_AddingNewCardNegative: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}