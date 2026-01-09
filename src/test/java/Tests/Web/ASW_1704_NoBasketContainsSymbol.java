package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1704_NoBasketContainsSymbol extends BaseTestWeb {

	@Test(priority = 1)
	public void ASW_1704_NoBasketContainsSymbol() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_1704_NoBasketContainsSymbol",scriptname);
			sideBarMenuPage.clickOrdersButton();
			orderPage.selectBasket();
			orderPage.EditBasketNameAndTypeNameContainsSymbols("sdf","<]sd");


			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_1704_NoBasketContainsSymbol",
					"Error on ASW_1704_NoBasketContainsSymbol: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}