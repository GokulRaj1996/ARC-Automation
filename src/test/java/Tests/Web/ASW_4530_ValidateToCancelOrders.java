package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_4530_ValidateToCancelOrders extends BaseTestWeb {

	@Test(priority = 1)
	public void ASW_4530_ValidateToCancelOrders() {
		String scriptname = this.getClass().getName();
		try {
			//perftest user
			ReportManager.CreateResultFile("ASW_4530_ValidateToCancelOrders",scriptname);
			sideBarMenuPage.clickOrdersButton();
			orderPage.selectBasket();
			orderPage.FromExecutedOrderSelectOrderAndCancel("sdf");



			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_4530_ValidateToCancelOrders",
					"Error on ASW_4530_ValidateToCancelOrders: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}