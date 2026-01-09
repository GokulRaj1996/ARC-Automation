package Tests.Android.UCM;

import Pages.UCM.Android.UCM_6688_InternalTransfer_IB_IB;
import Tests.BaseTest;
import org.testng.annotations.Test;


import Report.ReportManager;

public class Android_UCM_6688_InternalTransfer_IB_IB extends BaseTest {

	UCM_6688_InternalTransfer_IB_IB InternalTransfer_IB_IB ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_IB_IB  = new UCM_6688_InternalTransfer_IB_IB(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_IB_IB ",scriptname);
			InternalTransfer_IB_IB.InternalTransfer_IB_IB();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_IB_IB ",
					"Error on InternalTransfer_IB_IB : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
