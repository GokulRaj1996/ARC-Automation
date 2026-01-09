package Tests.Android.UCM;

import Pages.UCM.Android.UCM_6685_InternalTransfer_IB_LB;
import Tests.BaseTest;
import org.testng.annotations.Test;


import Report.ReportManager;

public class Android_UCM_6685_InternalTransfer_IB_LB extends BaseTest {

	
	UCM_6685_InternalTransfer_IB_LB InternalTransfer_IB_LB ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_IB_LB  = new UCM_6685_InternalTransfer_IB_LB(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_IB_LB ",scriptname);
			InternalTransfer_IB_LB.InternalTransfer_IB_LB();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_IB_LB ",
					"Error on InternalTransfer_IB_LB : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
