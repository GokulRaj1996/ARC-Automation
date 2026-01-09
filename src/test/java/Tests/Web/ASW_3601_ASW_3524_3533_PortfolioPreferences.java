package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_3601_ASW_3524_3533_PortfolioPreferences extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_3601_ASW_3524_3533_PortfolioPreferences() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_3601_ASW_3524_3533_PortfolioPreferences",scriptname);
			landingPage.clickUserAvatar();
			landingPage.clickSettingsButtton();
			settingsPage.clickPortfolioPreferenceButton();
			settingsPage.verifyPortfolioNameAmountToggleButton();

			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_3601_ASW_3524_3533_PortfolioPreferences",
					"Error on ASW_3601_ASW_3524_3533_PortfolioPreferences: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}