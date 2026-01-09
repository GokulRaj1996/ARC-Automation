package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1218_ValidateSellMarketOrder extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_1218_ValidateSellMarketOrder() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_1218_ValidateSellMarketOrder",scriptname);
			sideBarMenuPage.clickTradeButton();
			tradePage.selectStockForSell("1020");
			tradePage.validateMarketFunctionality();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_1218_ValidateSellMarketOrder",
					"Error on ASW_1218_ValidateSellMarketOrder: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}