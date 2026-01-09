package Tests.Web;

import Pages.Web.PortFoliosPage;
import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_557_Global_Portfolio_Landing_Screen_Check_info_below_asset_allocation_Bar_international_market extends BaseTestWeb {

	PortFoliosPage  Global_Portfolio_Landing_PageCheck ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void portfolio_screen_2nd_section() {

		Global_Portfolio_Landing_PageCheck  = new PortFoliosPage(driver);
		ReportManager = new ReportManager(driver);

		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("ASW_557_Global_Portfolio_Landing_Screen_Check_info_below_asset_allocation_Bar_international_market",scriptname);
			Global_Portfolio_Landing_PageCheck.ASW_557_Check_info_below_asset_allocation_Bar_international_Funds();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_557_Global_Portfolio_Landing_Screen_Check_info_below_asset_allocation_Bar_international_market ",
					"Error on fetching the portfolio details second section : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
