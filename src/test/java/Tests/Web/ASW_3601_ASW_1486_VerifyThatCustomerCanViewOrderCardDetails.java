package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_3601_ASW_1486_VerifyThatCustomerCanViewOrderCardDetails extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_1486_new() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_3601_ASW_1486_VerifyThatCustomerCanViewOrderCardDetails",scriptname);
			sideBarMenuPage.clickOrdersButton();
			orderPage.validateOrderList();
//			orderPage.validateOrderDetails();
			orderPage.verifyOrderDetails();

			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_3601_ASW_1486_VerifyThatCustomerCanViewOrderCardDetails",
					"Error on ASW_3601_ASW_1486_VerifyThatCustomerCanViewOrderCardDetails: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}