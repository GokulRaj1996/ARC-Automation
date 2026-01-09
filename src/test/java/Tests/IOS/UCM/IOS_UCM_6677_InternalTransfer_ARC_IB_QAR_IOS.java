package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6671_InternalTransfer_ARC_IB_EUR_IOS;
import Report.ReportManager;

public class IOS_UCM_6677_InternalTransfer_ARC_IB_QAR_IOS extends BaseTest {

	UCM_6671_InternalTransfer_ARC_IB_EUR_IOS InternalTransfer_ARC_IB_EUR_IOS;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_ARC_IB_EUR_IOS = new UCM_6671_InternalTransfer_ARC_IB_EUR_IOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_ARC_IB_EUR_IOS",scriptname);
			InternalTransfer_ARC_IB_EUR_IOS.InternalTransfer_ARC_IB_EUR_IOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_ARC_IB_EUR_IOS",
					"Error on InternalTransfer_ARC_IB_EUR_IOS: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
