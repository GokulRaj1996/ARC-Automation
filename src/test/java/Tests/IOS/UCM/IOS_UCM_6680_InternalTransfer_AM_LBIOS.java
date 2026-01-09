package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6680_InternalTransfer_AM_LBIOS;
import Report.ReportManager;

public class IOS_UCM_6680_InternalTransfer_AM_LBIOS extends BaseTest {

	UCM_6680_InternalTransfer_AM_LBIOS InternalTransfer_AM_LBIOS;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_AM_LBIOS = new UCM_6680_InternalTransfer_AM_LBIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_AM_LBIOS",scriptname);
			InternalTransfer_AM_LBIOS.InternalTransfer_AM_LBIOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_AM_LBIOS",
					"Error on InternalTransfer_AM_LBIOS: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
