package Tests.Web;

import Pages.Web.PortFoliosPage;
import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_550_Global_Portfolio_Landing_Screen_Check_info_below_asset_allocation_Bar_Saudi_Market extends BaseTestWeb {

	PortFoliosPage  Global_Portfolio_Landing_PageCheck ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void portfolio_screen_2nd_section() {

		Global_Portfolio_Landing_PageCheck  = new PortFoliosPage(driver);
		ReportManager = new ReportManager(driver);

		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("ASW_550_Global_Portfolio_Landing_Screen_Check_info_below_asset_allocation_Bar_Saudi_Market",scriptname);
			Global_Portfolio_Landing_PageCheck.ASW_550_Check_info_below_asset_allocation_Bar_saudi_market();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_550_Global_Portfolio_Landing_Screen_Check_info_below_asset_allocation_Bar_Saudi_Market ",
					"Error on fetching the portfolio details second section : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
