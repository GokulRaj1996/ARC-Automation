package Tests.Regression.UCM.Android;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class Android_UCM_6930_InternalTransfer_IB_IB_KWD extends BaseTest {

	UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void InternalTransfer_IB_IB_KWD() {
		
		UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_6930_InternalTransfer_IB_IB_KWD",scriptname);
			UCMTransactionMasterPage.UCM_Tranactions("SuperAppDashboard","InternalTransfer", "IB", "International Portfolios", "Portfolio1", "None","USD");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash",
					"Error on WithdrawCash : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
