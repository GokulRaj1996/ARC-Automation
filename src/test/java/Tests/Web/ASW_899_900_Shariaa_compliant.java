package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_899_900_Shariaa_compliant extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_899_900_Shariaa_compliant() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_899_900_Shariaa_compliant",scriptname);
			sideBarMenuPage.clickTradeButton();
			tradePage.selectStockForBuy("SIBC");
			tradePage.validateMarketFunctionality();
			navigateToHomePage();
			sideBarMenuPage.clickTradeButton();

			tradePage.selectStockForBuy("SABB");
			tradePage.completeBuyWithoutToast();
			tradePage.validateErrorToast();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_899_900_Shariaa_compliant",
					"Error on ASW_899_900_Shariaa_compliant: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}