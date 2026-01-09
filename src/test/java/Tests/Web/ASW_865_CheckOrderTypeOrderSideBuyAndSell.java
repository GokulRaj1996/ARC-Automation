package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_865_CheckOrderTypeOrderSideBuyAndSell extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_865_CheckOrderTypeOrderSideBuyAndSell() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_865_CheckOrderTypeOrderSideBuyAndSell",scriptname);
			sideBarMenuPage.clickTradeButton();
			tradePage.selectStockForBuy("BJAZ");
			tradePage.validateBuyOrderOptionFunctionality();
			tradePage.validateSellOrderOptionFunctionality();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_865_CheckOrderTypeOrderSideBuyAndSell",
					"Error on ASW_865_CheckOrderTypeOrderSideBuyAndSell: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}