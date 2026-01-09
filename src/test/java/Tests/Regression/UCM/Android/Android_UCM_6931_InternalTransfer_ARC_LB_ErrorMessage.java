package Tests.Regression.UCM.Android;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class Android_UCM_6931_InternalTransfer_ARC_LB_ErrorMessage extends BaseTest {

	UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void InternalTransfer_ARC_LB_ErrorMessage() {
		
		UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_6931_InternalTransfer_ARC_LB_ErrorMessage",scriptname);
			//UCMTransactionMasterPage.UCM_Tranactions("SuperAppDashboard","InternalTransfer", "ARC", "Saudi Market Portfolios", "Portfolio1", "None","NA");
			new UCM_TransactionPage(driver)
			.clickOnInternalTransferButton()
			.selectTheSourceARC("InternalTransfer")
			.EnterTransactionAmountError("InternalTransfer")
			.ValidateError("InternalTransfer", "Amount exceeds available cash");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash",
					"Error on WithdrawCash : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
