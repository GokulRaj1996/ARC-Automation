package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6590_AddCash_ARB_ARC;
import Report.ReportManager;

public class Android_UCM_6590_AddCash_ARB_ARC extends BaseTest {

	UCM_6590_AddCash_ARB_ARC AddCash_ARB_ARC;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCash_ARB_ARC = new UCM_6590_AddCash_ARB_ARC(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			Report.ReportManager.CreateResultFile("AddCash_ARB_ARC",scriptname);
			AddCash_ARB_ARC.AddCash_ARB_ARC();
			Report.ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			Report.ReportManager.LogResult("micFail", "AddCash_ARB_ARC",
					"Error on AddCash_ARB_ARC: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
