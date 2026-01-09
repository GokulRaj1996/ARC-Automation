package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.Android.InternationalTradePage;
import Pages.Superapp.IOS.*;
import Pages.UCM.IOS.UCM_6687_InternalTransfer_IB_IBIOS;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17504_InternalTransfer_IB_IB extends BaseTest {

	UCM_6687_InternalTransfer_IB_IBIOS InternalTransfer_IB_IBIOS;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		InternalTransfer_IB_IBIOS = new UCM_6687_InternalTransfer_IB_IBIOS(driver);
		ReportManager = new ReportManager(driver);

		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("InternalTransfer_IB_IBIOS",scriptname);
			new TopBar(driver).selectProductOption("all products").checkAndSelectProduct("international");
			InternalTransfer_IB_IBIOS.InternalTransfer_LB_LBIOS();
			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_IB_IBIOS",
					"Error on InternalTransfer_IB_IBIOS: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
