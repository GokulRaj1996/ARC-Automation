package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_3601_ASW_3502_EditEmailAddress extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_3601_ASW_3502_EditEmailAddress() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_3601_ASW_3502_EditEmailAddress",scriptname);
			landingPage.clickUserAvatar();
			landingPage.clickSettingsButtton();
settingsPage.verifySettingsPageDetails();
			settingsPage.clickSecurityButton();
			securityPage.verifyFieldsInSecurity();
			settingsPage.clickProductPreferencesButton();
			securityPage.verifyProductPreferencesFields();

			settingsPage.clickPortfolioPreferenceButton();
			securityPage.verifyEnableDisablePortfolios();





			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_3601_ASW_3502_EditEmailAddress",
					"Error on ASW_3601_ASW_3502_EditEmailAddress: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}