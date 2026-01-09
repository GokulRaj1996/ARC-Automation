package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6661_InternalTransfer_ARC_AMIOS;
import Report.ReportManager;

public class IOS_UCM_6661_InternalTransfer_ARC_AMIOS extends BaseTest {

	UCM_6661_InternalTransfer_ARC_AMIOS InternalTransfer_ARC_AMIOS;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_ARC_AMIOS = new UCM_6661_InternalTransfer_ARC_AMIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_ARC_AMIOS",scriptname);
			InternalTransfer_ARC_AMIOS.InternalTransfer_ARC_AMIOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_ARC_AMIOS",
					"Error on InternalTransfer_ARC_AMIOS: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
