package Tests.IOS.SuperApp.Regression;

import Pages.UCM.IOS.UCM_6682_InternalTransfer_IB_ARCIOS;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17480_InternalTransfer_IB_ARC extends BaseTest {

	UCM_6682_InternalTransfer_IB_ARCIOS InternalTransfer_IB_ARCIOS;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_IB_ARCIOS = new UCM_6682_InternalTransfer_IB_ARCIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_IB_ARCIOS",scriptname);
			InternalTransfer_IB_ARCIOS.InternalTransfer_IB_ARCIOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_IB_ARCIOS",
					"Error on InternalTransfer_IB_ARCIOS: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
