package Tests.Web;

import Pages.Web.PortFoliosPage;
import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_533_Global_Portfolio_Landing_verify_links_are_clickable_first_section extends BaseTestWeb {

	PortFoliosPage  Global_Portfolio_Landing_PageCheck ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void clickable_buttons_1st_section() {

		Global_Portfolio_Landing_PageCheck  = new PortFoliosPage(driver);
		ReportManager = new ReportManager(driver);

		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("ASW_533_Global_Portfolio_Landing_verify_links_are_clickable_first_section",scriptname);
			Global_Portfolio_Landing_PageCheck.ASW_533_verify_clickable_links_1st_section();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_533_Global_Portfolio_Landing_verify_links_are_clickable_first_section ",
					"Error on navigating to the specific flows : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
