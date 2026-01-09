package Tests.Android.UCM;

import Pages.UCM.Android.UCM_6678_InternalTransfer_AM_IB_QAR;
import Tests.BaseTest;
import org.testng.annotations.Test;


import Report.ReportManager;

public class Android_UCM_6678_InternalTransfer_AM_IB_QAR extends BaseTest {

	UCM_6678_InternalTransfer_AM_IB_QAR InternalTransfer_AM_IB_QAR ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_AM_IB_QAR  = new UCM_6678_InternalTransfer_AM_IB_QAR(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_AM_IB_QAR ",scriptname);
			InternalTransfer_AM_IB_QAR.InternalTransfer_AM_IB_QAR();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_AM_IB_QAR ",
					"Error on InternalTransfer_AM_IB_QAR : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
