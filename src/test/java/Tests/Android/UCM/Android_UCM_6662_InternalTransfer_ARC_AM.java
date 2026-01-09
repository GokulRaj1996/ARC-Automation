package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6662_InternalTransfer_ARC_AM;
import Report.ReportManager;

public class Android_UCM_6662_InternalTransfer_ARC_AM extends BaseTest {

	UCM_6662_InternalTransfer_ARC_AM InternalTransfer_ARC_AM;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_ARC_AM = new UCM_6662_InternalTransfer_ARC_AM(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_ARC_AM",scriptname);
			InternalTransfer_ARC_AM.InternalTransfer_ARC_AM();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_ARC_AM",
					"Error on InternalTransfer_ARC_AM: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
