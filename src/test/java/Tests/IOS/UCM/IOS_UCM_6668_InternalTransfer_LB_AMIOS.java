package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6668_InternalTransfer_LB_AMIOS;
import Report.ReportManager;

public class IOS_UCM_6668_InternalTransfer_LB_AMIOS extends BaseTest {

	UCM_6668_InternalTransfer_LB_AMIOS InternalTransfer_LB_AMIOS;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_LB_AMIOS = new UCM_6668_InternalTransfer_LB_AMIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_LB_AMIOS",scriptname);
			InternalTransfer_LB_AMIOS.InternalTransfer_LB_AMIOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_LB_AMIOS",
					"Error on InternalTransfer_LB_AMIOS: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
