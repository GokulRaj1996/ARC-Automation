package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1702_EditOrder extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_1702_EditOrder() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_1702_EditOrder",scriptname);
			sideBarMenuPage.clickTradeButton();
			tradePage.selectStockForBuy("BJAZ");
			tradePage.validateMarketFunctionality();
			navigateToHomePage();
			sideBarMenuPage.clickOrdersButton();
			orderPage.selectFirstOrder();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_1702_EditOrder",
					"Error on ASW_1702_EditOrder: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}