package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_3601_ASW_1724_1725_1693_1638_3490_3488_checkCustomerCanViewAllHisCreatedBaskets extends BaseTestWeb {

	@Test(priority = 1)
	public void ASW_3601_ASW_1724_1725_1693_1638_3490_3488_checkCustomerCanViewAllHisCreatedBaskets() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_3601_ASW_1724_1725_1693_1638_3490_3488_checkCustomerCanViewAllHisCreatedBaskets",scriptname);
			sideBarMenuPage.clickOrdersButton();
			orderPage.selectBasket();
			orderPage.verifyBasketNameStatusExpiryDate("BasketAutomation");
			orderPage.verifyCriteria("BasketAutomation");
			orderPage.verifyNavigatedToBasketDetails("BasketAutomation");
			orderPage.verifyEditBasket("BasketAutomation","newBasketAutomation");
			orderPage.verifyEditBasket("newBasketAutomation","BasketAutomation");
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_3601_ASW_1724_1725_1693_1638_3490_3488_checkCustomerCanViewAllHisCreatedBaskets",
					"Error on ASW_3601_ASW_1724_1725_1693_1638_3490_3488_checkCustomerCanViewAllHisCreatedBaskets: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}