package Tests.Regression.UCM.Android;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class Android_UCM_6809_InternalTransfer_LB_LB extends BaseTest {

	UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void InternalTransfer_LB_LB() {
		
		UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_6809_InternalTransfer_LB_LB",scriptname);
			//UCMTransactionMasterPage.UCM_Tranactions("SuperAppDashboard","InternalTransfer", "LB", "Saudi Market Portfolios", "Portfolio1", "None","NA");
			new UCM_TransactionPage(driver)
			.clickOnInternalTransferButton()
			.selectTheSourceLB("InternalTransfer")
			.selectThePortfolio("InternalTransfer")
			.EnterTransactionAmount("InternalTransfer")
			.selectTheDestinationSaudiMarketPortfolios("Saudi Market Portfolios","InternalTransfer")
			.clickOnTransferCashButton()
			.clickOnConfirmButton()
			.EnterOTP("None")
			.ValidateTransaction("InternalTransfer");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash",
					"Error on WithdrawCash : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
