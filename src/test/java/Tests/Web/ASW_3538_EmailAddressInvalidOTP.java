package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_3538_EmailAddressInvalidOTP extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_3502_EmailAddressInvalidOTP() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_3502_EmailAddressInvalidOTP",scriptname);
			landingPage.clickUserAvatar();
			landingPage.clickSettingsButtton();
settingsPage.verifySettingsPageDetails();
			settingsPage.clickSecurityButton();
			securityPage.verifyFieldsInSecurity();
			settingsPage.clickProductPreferencesButton();
			securityPage.verifyProductPreferencesFields();

			settingsPage.clickPortfolioPreferenceButton();
			securityPage.verifyInvalidOTP();





			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_3502_EmailAddressInvalidOTP",
					"Error on ASW_3502_EmailAddressInvalidOTP: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}