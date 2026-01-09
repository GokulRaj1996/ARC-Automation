package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6659_InternalTransfer_ARC_LBIOS;
import Report.ReportManager;

public class IOS_UCM_6659_InternalTransfer_ARC_LBIOS extends BaseTest {

	UCM_6659_InternalTransfer_ARC_LBIOS InternalTransfer_ARC_LBIOS;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_ARC_LBIOS = new UCM_6659_InternalTransfer_ARC_LBIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_ARC_LBIOS",scriptname);
			InternalTransfer_ARC_LBIOS.InternalTransfer_ARC_LBIOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_ARC_LBIOS",
					"Error on InternalTransfer_ARC_LBIOS: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
