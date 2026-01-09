package Tests.Android.UCM;

import Pages.UCM.Android.UCM_6674_InternalTransfer_AM_ARC;
import Tests.BaseTest;
import org.testng.annotations.Test;


import Report.ReportManager;

public class Android_UCM_6674_InternalTransfer_AM_ARC extends BaseTest {

	UCM_6674_InternalTransfer_AM_ARC InternalTransfer_AM_ARC;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_AM_ARC = new UCM_6674_InternalTransfer_AM_ARC(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_AM_ARC",scriptname);
			InternalTransfer_AM_ARC.InternalTransfer_AM_ARC();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_AM_ARC",
					"Error on InternalTransfer_AM_ARC: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
