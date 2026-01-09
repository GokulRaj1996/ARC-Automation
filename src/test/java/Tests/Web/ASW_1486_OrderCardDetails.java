package Tests.Web;

import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1486_OrderCardDetails extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_1486_OrderCardDetails() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_1486_OrderCardDetails";
		try {
			ReportManager.CreateResultFile("ASW_1486_OrderCardDetails",scriptname);
			sideBarMenuPage.clickOrdersButton();

			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_1486_OrderCardDetails",
					"Error on ASW_1486_OrderCardDetails: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
