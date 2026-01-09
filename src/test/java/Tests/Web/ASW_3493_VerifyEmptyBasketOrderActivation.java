package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_3493_VerifyEmptyBasketOrderActivation extends BaseTestWeb {

	@Test(priority = 1)
	public void ASW_17_ASW_3493_VerifyEmptyBasketOrderActivation() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_17_ASW_3493_VerifyEmptyBasketOrderActivation",scriptname);
			sideBarMenuPage.clickOrdersButton();
			orderPage.selectBasket();
			orderPage.verifyActivateBasket("sdf1");



			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_3601_ASW_1724_1725_1693_1638_3490_3488_checkCustomerCanViewAllHisCreatedBaskets",
					"Error on ASW_3601_ASW_1724_1725_1693_1638_3490_3488_checkCustomerCanViewAllHisCreatedBaskets: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}