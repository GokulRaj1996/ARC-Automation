package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_11592_Edit_Personal_Info;
import Pages.Superapp.SanityPages.ASA_17595_SuperApp_LiteMode;
import org.testng.annotations.Test;

import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_16379_Edit_Personal_Info extends BaseTest {

	
	ASA_11592_Edit_Personal_Info editpersonalInfo;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void EditPersonalData() {
		
		editpersonalInfo = new ASA_11592_Edit_Personal_Info(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("EditPersonalInfo",scriptname);
			new ASA_17595_SuperApp_LiteMode(driver).click_ProfileIcon();
			editpersonalInfo.editpersonalInfo();
			BaseTest.executionStatus="Success";
			Report.ReportManager.navigatetoHome();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Edit Personal Info",
					"Error on Edit Personal Info: /n" + e.getMessage());
			e.printStackTrace();

		}

	}

}
