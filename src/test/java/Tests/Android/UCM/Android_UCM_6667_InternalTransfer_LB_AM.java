package Tests.Android.UCM;

import Pages.UCM.Android.UCM_6667_InternalTransfer_LB_AM;
import Tests.BaseTest;
import org.testng.annotations.Test;


import Report.ReportManager;

public class Android_UCM_6667_InternalTransfer_LB_AM extends BaseTest {

	UCM_6667_InternalTransfer_LB_AM InternalTransfer_LB_AM;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_LB_AM = new UCM_6667_InternalTransfer_LB_AM(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_LB_AM",scriptname);
			InternalTransfer_LB_AM.InternalTransfer_LB_AM();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_LB_AM",
					"Error on InternalTransfer_LB_AM: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
