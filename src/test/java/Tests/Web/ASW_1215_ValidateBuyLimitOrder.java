package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1215_ValidateBuyLimitOrder extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_1215_ValidateBuyLimitOrder() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_1215_ValidateBuyLimitOrder",scriptname);
			sideBarMenuPage.clickTradeButton();
			tradePage.selectStockForBuy("BJAZ");
			tradePage.validateLimitFunctionality();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_1215_ValidateBuyLimitOrder",
					"Error on ASW_1215_ValidateBuyLimitOrder: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}