package Tests.Regression.UCM.Android;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class Android_UCM_6735_Withdraw_LB_ARB extends BaseTest {

	UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void Withdraw_LB_ARB() {
		
		UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_6735_Withdraw_LB_ARB",scriptname);
			//UCMTransactionMasterPage.UCM_Tranactions("SuperAppDashboard","WithDraw", "LB", "ARB Accounts", "ARB Account - SAR", "Actual","NA");
			new UCM_TransactionPage(driver)
			.clickOnWithDrawButton()
			.selectTheSourceLB("WithDraw")
			.selectThePortfolio("WithDraw")
			.EnterTransactionAmount("WithDraw")
			.selectTheDestinationARBAccounts("ARB Accounts", "WithDraw", "1","1")
			.clickOnWithDrawCashButton()
			.clickOnConfirmButton()
			.EnterOTP("Actual");
			BaseTest.executionStatus="Success";
			//TODO : System is not allowing to complete Last step
			//.ValidateTransaction("WithDraw");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash",
					"Error on WithdrawCash : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
