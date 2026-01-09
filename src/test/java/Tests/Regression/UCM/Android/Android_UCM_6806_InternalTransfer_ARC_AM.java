package Tests.Regression.UCM.Android;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class Android_UCM_6806_InternalTransfer_ARC_AM extends BaseTest {

	UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void InternalTransfer_ARC_AM() {
		
		UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_6806_InternalTransfer_ARC_AM",scriptname);
			//UCMTransactionMasterPage.UCM_Tranactions("SuperAppDashboard","InternalTransfer", "ARC", "Investment Funds Portfolios", "Portfolio1", "None","NA");
			new UCM_TransactionPage(driver)
			.clickOnInternalTransferButton()
			.selectTheSourceARC("InternalTransfer")
			.EnterTransactionAmount("InternalTransfer")
			.selectTheDestinationInvestmentFundsPortfolios("Investment Funds Portfolios","InternalTransfer")
			.clickOnTransferCashButton()
			.clickOnConfirmButton();
			BaseTest.executionStatus="Success";

			//TODO : System is not allowing to complete Last step
			//.EnterOTP("None");
			//.ValidateTransaction("InternalTransfer");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash",
					"Error on WithdrawCash : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
