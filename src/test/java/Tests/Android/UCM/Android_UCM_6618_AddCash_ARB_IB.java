package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6618_AddCash_ARB_IB;
import Report.ReportManager;

public class Android_UCM_6618_AddCash_ARB_IB extends BaseTest {

	UCM_6618_AddCash_ARB_IB AddCash_ARB_IB;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCash_ARB_IB = new UCM_6618_AddCash_ARB_IB(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			Report.ReportManager.CreateResultFile("AddCash_ARB_IB",scriptname);
			AddCash_ARB_IB.AddCash_ARB_IB();
			Report.ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			Report.ReportManager.LogResult("micFail", "AddCash_ARB_IB",
					"Error on AddCash_ARB_IB: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
