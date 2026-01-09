package Tests.Web;

import Pages.Web.PortFoliosPage;
import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_546_Global_Portfolio_Landing_Screen_Check_Details_2nd_section extends BaseTestWeb {

	PortFoliosPage  Global_Portfolio_Landing_PageCheck ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void portfolio_screen_2nd_section() {

		Global_Portfolio_Landing_PageCheck  = new PortFoliosPage(driver);
		ReportManager = new ReportManager(driver);

		String scriptname = this.getClass().getSimpleName();
		try {

			ReportManager.CreateResultFile("ASW_546_Global_Portfolio_Landing_Screen_Check_Details_2nd_section",scriptname);
			Global_Portfolio_Landing_PageCheck.ASW_546_check_details_at_2nd_section();

			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_546_Global_Portfolio_Landing_Screen_Check_Details_2nd_section ",
					"Error on fetching the portfolio details second section : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
