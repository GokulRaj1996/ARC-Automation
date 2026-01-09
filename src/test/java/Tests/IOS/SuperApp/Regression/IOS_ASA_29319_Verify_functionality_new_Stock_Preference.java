package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.PersonalInformationPage;
import Pages.Superapp.IOS.Profile_SettingsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.SanityPages.ASA_11593_Edit_Personal_InfoIOS;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29319_Verify_functionality_new_Stock_Preference extends BaseTest {

	
	ASA_11593_Edit_Personal_InfoIOS EditpersonalInfo;
	@Test(priority = 1)
	public void Verify_functionality_new_Stock_Preference() {
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Verify_functionality_new_Stock_Preference",scriptname);
			new TopBar(driver).clickOnProfileIcon();
			new Profile_SettingsPage(driver).verifyshariacompanylist();
			new TopBar(driver).clickOnProfileIcon();
			new Profile_SettingsPage(driver).disableshariacompanylist();
			new TopBar(driver).clickOnBackBtn()
					.clickOnBackBtn()
					.clickOnBackBtn();
			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Edit Personal Info",
					"Error on Edit Personal Info: /n" + e.getMessage());
			e.printStackTrace();

		}

	}

}
