package Tests.Android.UCM;

import Pages.UCM.Android.UCM_6670_InternalTransfer_LB_IB_GBP;
import Tests.BaseTest;
import org.testng.annotations.Test;


import Report.ReportManager;

public class Android_UCM_6670_InternalTransfer_LB_IB_GBP extends BaseTest {

	UCM_6670_InternalTransfer_LB_IB_GBP InternalTransfer_LB_IB_GBP;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_LB_IB_GBP = new UCM_6670_InternalTransfer_LB_IB_GBP(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_LB_IB_GBP",scriptname);
			InternalTransfer_LB_IB_GBP.InternalTransfer_LB_IB_GBP();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_LB_IB_GBP",
					"Error on InternalTransfer_LB_IB_GBP: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
