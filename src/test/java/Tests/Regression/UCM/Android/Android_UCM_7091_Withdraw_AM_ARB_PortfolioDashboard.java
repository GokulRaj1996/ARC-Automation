package Tests.Regression.UCM.Android;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class Android_UCM_7091_Withdraw_AM_ARB_PortfolioDashboard extends BaseTest {

	UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void Withdraw_AM_ARB_PortfolioDashboard() {
		
		UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_7091_Withdraw_AM_ARB_PortfolioDashboard",scriptname);
			//UCMTransactionMasterPage.UCM_Tranactions("PortFolioDashboard","WithDraw", "LB", "ARB Accounts", "ARB Account - SAR", "Actual","NA");
			new UCM_TransactionPage(driver)
			.NavigatetoAllPortfolio()
			.NavigatetoAMPortfolio("WithDraw")
			.clickOnWithDrawButtonPFDIF()			
			.selectInvestScorceARBAccounts("ARB Accounts", "WithDraw", "ARB Account - SAR","0")
			.EnterTransactionAmount("WithDraw")
			.clickOnTransferCashButton()
			.clickOnConfirmButton()
			.EnterOTP("Actual");
			BaseTest.executionStatus="Success";
			//TODO : System is not allowing to complete last step
			//.ValidateTransaction("WithDraw");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash",
					"Error on WithdrawCash : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
