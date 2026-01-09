package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1220_ValidateBuyMarketOrder extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_1220_ValidateBuyMarketOrder() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_1220_ValidateBuyMarketOrder",scriptname);
			sideBarMenuPage.clickTradeButton();
			tradePage.selectStockForBuy("BJAZ");
			tradePage.validateMarketFunctionality();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_1220_ValidateBuyMarketOrder",
					"Error on ASW_1220_ValidateBuyMarketOrder: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}