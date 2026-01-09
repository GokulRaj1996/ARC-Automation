package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1731_NoBasket extends BaseTestWeb {

	@Test(priority = 1)
	public void ASW_1731_NoBasket() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_1731_NoBasket",scriptname);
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
			ReportManager.LogResult("micFail", "ASW_1731_NoBasket",
					"Error on ASW_1731_NoBasket: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}