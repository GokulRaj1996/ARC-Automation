package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6669_InternalTransfer_LB_IB_GBP_IOS;
import Report.ReportManager;

public class IOS_UCM_6669_InternalTransfer_LB_IB_GBP_IOS extends BaseTest {

	UCM_6669_InternalTransfer_LB_IB_GBP_IOS InternalTransfer_LB_IB_GBP_IOS;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_LB_IB_GBP_IOS = new UCM_6669_InternalTransfer_LB_IB_GBP_IOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_LB_IB_GBP_IOS",scriptname);
			InternalTransfer_LB_IB_GBP_IOS.InternalTransfer_LB_IB_GBP_IOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_LB_IB_GBP_IOS",
					"Error on InternalTransfer_LB_IB_GBP_IOS: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
