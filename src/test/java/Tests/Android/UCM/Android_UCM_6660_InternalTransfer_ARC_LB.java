package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6660_InternalTransfer_ARC_LB;
import Report.ReportManager;

public class Android_UCM_6660_InternalTransfer_ARC_LB extends BaseTest {

	UCM_6660_InternalTransfer_ARC_LB InternalTransfer_ARC_LB;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_ARC_LB = new UCM_6660_InternalTransfer_ARC_LB(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_ARC_LB",scriptname);
			InternalTransfer_ARC_LB.InternalTransfer_ARC_LB();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_ARC_LB",
					"Error on InternalTransfer_ARC_LB: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
