package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1701_1699_checkBasket_Name_not_supposed_to_be_empty extends BaseTestWeb {

	@Test(priority = 1)
	public void ASW_1701_1699_NoBasketNameEmpty() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_1701_1699_checkBasket_Name_not_supposed_to_be_empty",scriptname);
			sideBarMenuPage.clickOrdersButton();
			orderPage.selectBasket();
			orderPage.EditBasketNameAndClearName("sdf");


			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_1701_1699_checkBasket_Name_not_supposed_to_be_empty",
					"Error on ASW_1701_1699_checkBasket_Name_not_supposed_to_be_empty: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}