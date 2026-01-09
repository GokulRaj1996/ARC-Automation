package Tests.Android.UCM;

import Pages.UCM.Android.UCM_6675_InternalTransfer_AM_AM;
import Tests.BaseTest;
import org.testng.annotations.Test;


import Report.ReportManager;

public class Android_UCM_6675_InternalTransfer_AM_AM extends BaseTest {

	UCM_6675_InternalTransfer_AM_AM InternalTransfer_AM_AM ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_AM_AM  = new UCM_6675_InternalTransfer_AM_AM(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_AM_AM ",scriptname);
			InternalTransfer_AM_AM.InternalTransfer_AM_AM();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_AM_AM ",
					"Error on InternalTransfer_AM_AM : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
