package Tests.Android.UCM;

import Pages.UCM.Android.UCM_6672_InternalTransfer_ARC_IB_EUR;
import Tests.BaseTest;
import org.testng.annotations.Test;


import Report.ReportManager;

public class Android_UCM_6672_InternalTransfer_ARC_IB_EUR extends BaseTest {

	UCM_6672_InternalTransfer_ARC_IB_EUR InternalTransfer_ARC_IB_EUR;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_ARC_IB_EUR = new UCM_6672_InternalTransfer_ARC_IB_EUR(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_ARC_IB_EUR",scriptname);
			InternalTransfer_ARC_IB_EUR.InternalTransfer_ARC_IB_EUR();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_ARC_IB_EUR",
					"Error on InternalTransfer_ARC_IB_EUR: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
