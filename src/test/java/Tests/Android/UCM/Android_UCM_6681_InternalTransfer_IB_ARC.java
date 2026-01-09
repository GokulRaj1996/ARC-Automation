package Tests.Android.UCM;

import Pages.UCM.Android.UCM_6681_InternalTransfer_IB_ARC;
import Tests.BaseTest;
import org.testng.annotations.Test;


import Report.ReportManager;

public class Android_UCM_6681_InternalTransfer_IB_ARC extends BaseTest {

	UCM_6681_InternalTransfer_IB_ARC InternalTransfer_IB_AR ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_IB_AR  = new UCM_6681_InternalTransfer_IB_ARC(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_IB_AR ",scriptname);
			InternalTransfer_IB_AR.InternalTransfer_IB_ARC();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_IB_AR ",
					"Error on InternalTransfer_IB_AR : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
