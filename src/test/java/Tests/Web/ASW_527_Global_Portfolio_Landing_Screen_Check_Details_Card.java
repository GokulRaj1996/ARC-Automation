package Tests.Web;

import Pages.Web.PortFoliosPage;
import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_527_Global_Portfolio_Landing_Screen_Check_Details_Card extends BaseTestWeb {

	PortFoliosPage  Global_Portfolio_Landing_PageCheck ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void portfolio_screen_1st_section() {

		Global_Portfolio_Landing_PageCheck  = new PortFoliosPage(driver);
		ReportManager = new ReportManager(driver);

		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("ASW_527_check_total_cash_value_1st_card",scriptname);
			Global_Portfolio_Landing_PageCheck.ASW_527_check_portfolio_1st_section_details();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_527_check_total_cash_value_1st_card ",
					"Error on fetching the portfolio details first section : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
