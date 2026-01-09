package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6666_InternalTransfer_LB_LBIOS;
import Report.ReportManager;

public class IOS_UCM_6666_InternalTransfer_LB_LBIOS extends BaseTest {

	UCM_6666_InternalTransfer_LB_LBIOS InternalTransfer_LB_LBIOS;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_LB_LBIOS = new UCM_6666_InternalTransfer_LB_LBIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_LB_LBIOS",scriptname);
			InternalTransfer_LB_LBIOS.InternalTransfer_LB_LBIOS();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_LB_LBIOS",
					"Error on InternalTransfer_LB_LBIOS: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
