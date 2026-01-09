package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Profile_SettingsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.SanityPages.ASA_11593_Edit_Personal_InfoIOS;
import Pages.Superapp.IOS.PersonalInformationPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17532_Edit_Personal_InfoIOS extends BaseTest {

	
	ASA_11593_Edit_Personal_InfoIOS EditpersonalInfo;

	@Test(priority = 1)
	public void EditPersonalData() {
		EditpersonalInfo = new ASA_11593_Edit_Personal_InfoIOS(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("EditPersonalInfo",scriptname);
			EditpersonalInfo.editpersonalInfo();
			new TopBar(driver).clickOnProfileIcon();
			new Profile_SettingsPage(driver).clickOnPersonalInfo();
			new PersonalInformationPage(driver).clickOnEditEmail();
			new TopBar(driver).clickOnBackBtn();
			new PersonalInformationPage(driver).clickOnEditPhoneNumber();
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
