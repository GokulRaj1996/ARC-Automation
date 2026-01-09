package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6622_AddCash_Visa_ARC;
import Report.ReportManager;

public class Android_UCM_6622_AddCash_Visa_ARC extends BaseTest {

	UCM_6622_AddCash_Visa_ARC AddCash_Visa_ARC;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCash_Visa_ARC = new UCM_6622_AddCash_Visa_ARC(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddCash_Visa_ARC",scriptname);
			AddCash_Visa_ARC.AddCash_MasterCard_ARC();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddCash_Visa_ARC",
					"Error on AddCash_MasterCard_ARC: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
