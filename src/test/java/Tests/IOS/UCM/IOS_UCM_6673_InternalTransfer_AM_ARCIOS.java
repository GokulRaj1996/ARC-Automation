package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6673_InternalTransfer_AM_ARCIOS;
import Report.ReportManager;

public class IOS_UCM_6673_InternalTransfer_AM_ARCIOS extends BaseTest {

	UCM_6673_InternalTransfer_AM_ARCIOS InternalTransfer_AM_ARCIOS;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_AM_ARCIOS = new UCM_6673_InternalTransfer_AM_ARCIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_AM_ARCIOS",scriptname);
			InternalTransfer_AM_ARCIOS.InternalTransfer_AM_ARCIOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_AM_ARCIOS",
					"Error on InternalTransfer_AM_ARCIOS: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
