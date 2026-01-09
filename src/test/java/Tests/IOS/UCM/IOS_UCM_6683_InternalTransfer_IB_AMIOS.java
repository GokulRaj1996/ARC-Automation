package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6683_InternalTransfer_IB_AMIOS;
import Report.ReportManager;

public class IOS_UCM_6683_InternalTransfer_IB_AMIOS extends BaseTest {

	UCM_6683_InternalTransfer_IB_AMIOS InternalTransfer_IB_AMIOS;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_IB_AMIOS = new UCM_6683_InternalTransfer_IB_AMIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_IB_AMIOS",scriptname);
			InternalTransfer_IB_AMIOS.InternalTransfer_LB_AMIOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_IB_AMIOS",
					"Error on InternalTransfer_IB_AMIOS: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
