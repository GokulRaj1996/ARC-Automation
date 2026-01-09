package Tests.Android.UCM;

import Pages.UCM.Android.UCM_6679_InternalTransfer_AM_LB;
import Tests.BaseTest;
import org.testng.annotations.Test;


import Report.ReportManager;

public class Android_UCM_6679_InternalTransfer_AM_LB extends BaseTest {

	UCM_6679_InternalTransfer_AM_LB InternalTransfer_AM_LB ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_AM_LB  = new UCM_6679_InternalTransfer_AM_LB(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_AM_LB ",scriptname);
			InternalTransfer_AM_LB.InternalTransfer_AM_LB();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_AM_LB ",
					"Error on InternalTransfer_AM_LB : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
