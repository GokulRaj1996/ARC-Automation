package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_896_PlaceSellOrderWithAllValidityType extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_896_PlaceSellOrderWithAllValidityType() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_896_PlaceSellOrderWithAllValidityType",scriptname);
			sideBarMenuPage.clickTradeButton();
			tradePage.selectStockForBuy("RIBL");
			tradePage.cancelBuyStock();
			tradePage.validateValidityFunctionality();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_896_PlaceSellOrderWithAllValidityType",
					"Error on ASW_896_PlaceSellOrderWithAllValidityType: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}