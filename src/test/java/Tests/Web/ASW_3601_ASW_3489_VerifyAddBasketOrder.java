package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_3601_ASW_3489_VerifyAddBasketOrder extends BaseTestWeb {

	@Test(priority = 1)
	public void ASW_3601_ASW_3489_VerifyAddBasketOrder() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_3601_ASW_3489_VerifyAddBasketOrder",scriptname);
			sideBarMenuPage.clickOrdersButton();
			orderPage.selectBasket();
			orderPage.ClickAddOrderInBasket("BasketAutomation");

			tradePage.selectStockForBuy("RIBL");
			tradePage.selectBasketForOrder("BasketAutomation");
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_3601_ASW_3489_VerifyAddBasketOrder",
					"Error on ASW_3601_ASW_3489_VerifyAddBasketOrder: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}