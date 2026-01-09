package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_3601_ASW_1588_1593_1594_1616_1617_OrdersVerifyInvestmentFunds extends BaseTestWeb {

	@Test(priority = 1)
	public void ASW_3601_ASW_1588_1593_1594_1616_1617_OrdersVerifyInvestmentFunds() {
		String scriptname = this.getClass().getName();
		try {
			//perftest user
			ReportManager.CreateResultFile("ASW_3601_ASW_1588_1593_1594_1616_1617_OrdersVerifyInvestmentFunds",scriptname);
			sideBarMenuPage.clickOrdersButton();
			orderPage.clickOnInvestmentFunds();
			orderPage.clickAndVerifyOnFirstInvestmentFunds();
			orderPage.verifyOrderDetailsInvestmentFunds();



			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_3601_ASW_1588_1593_1594_1616_1617_OrdersVerifyInvestmentFunds",
					"Error on ASW_3601_ASW_1588_1593_1594_1616_1617_OrdersVerifyInvestmentFunds: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}