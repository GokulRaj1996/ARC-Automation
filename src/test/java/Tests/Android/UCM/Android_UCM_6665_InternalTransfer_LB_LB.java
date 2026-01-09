package Tests.Android.UCM;

import Pages.UCM.Android.UCM_6665_InternalTransfer_LB_LB;
import Tests.BaseTest;
import org.testng.annotations.Test;


import Report.ReportManager;

public class Android_UCM_6665_InternalTransfer_LB_LB extends BaseTest {

	UCM_6665_InternalTransfer_LB_LB InternalTransfer_LB_LB;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_LB_LB = new UCM_6665_InternalTransfer_LB_LB(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_LB_LB",scriptname);
			InternalTransfer_LB_LB.InternalTransfer_LB_LB();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_LB_LB",
					"Error on InternalTransfer_LB_LB: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
