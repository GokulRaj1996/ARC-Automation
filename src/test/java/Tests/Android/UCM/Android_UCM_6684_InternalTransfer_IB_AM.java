package Tests.Android.UCM;

import Pages.UCM.Android.UCM_6684_InternalTransfer_IB_AM;
import Tests.BaseTest;
import org.testng.annotations.Test;


import Report.ReportManager;

public class Android_UCM_6684_InternalTransfer_IB_AM extends BaseTest {

	UCM_6684_InternalTransfer_IB_AM InternalTransfer_IB_AM ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_IB_AM  = new UCM_6684_InternalTransfer_IB_AM(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_IB_AM ",scriptname);
			InternalTransfer_IB_AM.InternalTransfer_IB_AM();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_IB_AM ",
					"Error on InternalTransfer_IB_AM : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
