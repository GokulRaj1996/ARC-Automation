package Tests.Web;

import Pages.Web.PortFoliosPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_561_Global_Portfolio_Landing_Screen_Check_details_asset_allocation_Bar extends BaseTestWeb {

	PortFoliosPage  Global_Portfolio_Landing_PageCheck ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void portfolio_screen_2nd_section() {

		Global_Portfolio_Landing_PageCheck  = new PortFoliosPage(driver);
		ReportManager = new ReportManager(driver);

		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("ASW_561_Global_Portfolio_Landing_Screen_Check_details_asset_allocation_Bar",scriptname);
			Global_Portfolio_Landing_PageCheck.ASW_561_Check_details_asset_allocation_Bar();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_561_Global_Portfolio_Landing_Screen_Check_details_asset_allocation_Bar ",
					"Error on fetching the portfolio details second section : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
