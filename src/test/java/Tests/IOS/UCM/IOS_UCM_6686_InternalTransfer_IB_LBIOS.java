package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6686_InternalTransfer_IB_LBIOS;
import Report.ReportManager;

public class IOS_UCM_6686_InternalTransfer_IB_LBIOS extends BaseTest {

	UCM_6686_InternalTransfer_IB_LBIOS InternalTransfer_IB_LBIOS;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_IB_LBIOS = new UCM_6686_InternalTransfer_IB_LBIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_IB_LBIOS",scriptname);
			InternalTransfer_IB_LBIOS.InternalTransfer_LB_LBIOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_IB_LBIOS",
					"Error on InternalTransfer_IB_LBIOS: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
