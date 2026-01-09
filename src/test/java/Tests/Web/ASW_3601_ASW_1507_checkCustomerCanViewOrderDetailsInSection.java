package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_3601_ASW_1507_checkCustomerCanViewOrderDetailsInSection extends BaseTestWeb {

	@Test(priority = 1)
	public void ASW_3601_ASW_1507_checkCustomerCanViewOrderDetailsInSection() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_3601_ASW_1507_checkCustomerCanViewOrderDetailsInSection",scriptname);
			sideBarMenuPage.clickOrdersButton();

			orderPage.validateOrderList();
//			orderPage.validateOrderListAsPerFilter();

			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_3601_ASW_1507_checkCustomerCanViewOrderDetailsInSection",
					"Error on ASW_3601_ASW_1507_checkCustomerCanViewOrderDetailsInSection: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}