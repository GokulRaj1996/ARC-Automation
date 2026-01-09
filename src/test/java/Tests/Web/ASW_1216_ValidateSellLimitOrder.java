
package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1216_ValidateSellLimitOrder extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_1216_ValidateSellLimitOrder() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_1216_ValidateSellLimitOrder",scriptname);
			sideBarMenuPage.clickTradeButton();
			tradePage.selectStockForSell("1060");
			tradePage.validateLimitFunctionality();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_1216_ValidateSellLimitOrder",
					"Error on ASW_1216_ValidateSellLimitOrder: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}