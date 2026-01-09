package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6663_InternalTransfer_LB_ARCIOS;
import Report.ReportManager;

public class IOS_UCM_6663_InternalTransfer_LB_ARCIOS extends BaseTest {

	UCM_6663_InternalTransfer_LB_ARCIOS InternalTransfer_LB_ARCIOS;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_LB_ARCIOS = new UCM_6663_InternalTransfer_LB_ARCIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_LB_ARCIOS",scriptname);
			InternalTransfer_LB_ARCIOS.InternalTransfer_LB_ARCIOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_LB_ARCIOS",
					"Error on InternalTransfer_LB_ARCIOS: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
