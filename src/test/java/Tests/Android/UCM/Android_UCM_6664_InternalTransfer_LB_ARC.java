package Tests.Android.UCM;

import Pages.UCM.Android.UCM_6664_InternalTransfer_LB_ARC;
import Tests.BaseTest;
import org.testng.annotations.Test;


import Report.ReportManager;

public class Android_UCM_6664_InternalTransfer_LB_ARC extends BaseTest {

	UCM_6664_InternalTransfer_LB_ARC InternalTransfer_LB_ARC;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_LB_ARC = new UCM_6664_InternalTransfer_LB_ARC(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_LB_ARC",scriptname);
			InternalTransfer_LB_ARC.InternalTransfer_LB_ARC();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_LB_ARC",
					"Error on InternalTransfer_LB_ARC: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
