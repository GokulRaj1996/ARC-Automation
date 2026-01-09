package Tests.Web;

import Pages.Web.PortFoliosPage;
import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_554_Global_Portfolio_Landing_Screen_Check_info_below_asset_allocation_Bar_investment_funds extends BaseTestWeb {

	PortFoliosPage  Global_Portfolio_Landing_PageCheck ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void portfolio_screen_2nd_section() {

		Global_Portfolio_Landing_PageCheck  = new PortFoliosPage(driver);
		ReportManager = new ReportManager(driver);

		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("ASW_554_Global_Portfolio_Landing_Screen_Check_info_below_asset_allocation_Bar_investment_funds",scriptname);
			Global_Portfolio_Landing_PageCheck.ASW_554_Check_info_below_asset_allocation_Bar_investment_funds();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_554_Global_Portfolio_Landing_Screen_Check_info_below_asset_allocation_Bar_investment_funds ",
					"Error on fetching the portfolio details second section : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
