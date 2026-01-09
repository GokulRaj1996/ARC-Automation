package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Profile_SettingsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.SanityPages.ASA_11593_Edit_Personal_InfoIOS;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29366_Verify_functionality_new_Sharia_compliant_list extends BaseTest {

	@Test(description = "IOS_ASA_29366_Verify_functionality_new_Sharia_compliant_list", groups = {"regression"})
	public void Verify_functionality_new_Stock_Preference() {
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("IOS_ASA_29366_Verify_functionality_new_Sharia_compliant_list",scriptname);
			new TopBar(driver).clickOnProfileIcon();
			new Profile_SettingsPage(driver).verifyshariacompanylist()
					.disableshariacompanylist();
			new TopBar(driver)
					.clickOnBackBtn();
			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify_functionality_new_Sharia_compliant_list",
					"Error on Verify_functionality_new_Sharia_compliant_list: /n" + e.getMessage());
			e.printStackTrace();

		}

	}

}
