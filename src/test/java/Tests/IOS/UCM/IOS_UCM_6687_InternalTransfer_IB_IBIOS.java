package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6687_InternalTransfer_IB_IBIOS;
import Report.ReportManager;

public class IOS_UCM_6687_InternalTransfer_IB_IBIOS extends BaseTest {

	UCM_6687_InternalTransfer_IB_IBIOS InternalTransfer_IB_IBIOS;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_IB_IBIOS = new UCM_6687_InternalTransfer_IB_IBIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			Report.ReportManager.CreateResultFile("InternalTransfer_IB_IBIOS",scriptname);
			InternalTransfer_IB_IBIOS.InternalTransfer_LB_LBIOS();
			Report.ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_IB_IBIOS",
					"Error on InternalTransfer_IB_IBIOS: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
