package Tests.IOS.SuperApp.Sanity;

import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_11593_Edit_Personal_InfoIOS;
import Report.ReportManager;
import Tests.BaseTest;

public class IOS_ASA_16384_Edit_Personal_InfoIOS extends BaseTest {

	
	ASA_11593_Edit_Personal_InfoIOS EditpersonalInfo;

	@Test(priority = 1)
	public void EditPersonalData() {
		EditpersonalInfo = new ASA_11593_Edit_Personal_InfoIOS(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("EditPersonalInfo",scriptname);
			EditpersonalInfo.editpersonalInfo();
			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Edit Personal Info",
					"Error on Edit Personal Info: /n" + e.getMessage());
			e.printStackTrace();

		}

	}

}
