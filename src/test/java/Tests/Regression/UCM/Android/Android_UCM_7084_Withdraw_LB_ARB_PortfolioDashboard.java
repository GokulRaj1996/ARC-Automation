package Tests.Regression.UCM.Android;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class Android_UCM_7084_Withdraw_LB_ARB_PortfolioDashboard extends BaseTest {

	UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void Withdraw_LB_ARB_PortfolioDashboard() {
		
		UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_7084_Withdraw_LB_ARB_PortfolioDashboard",scriptname);
			//UCMTransactionMasterPage.UCM_Tranactions("PortFolioDashboard","WithDraw", "LB", "ARB Accounts", "ARB Account - SAR", "Actual","NA");
			new UCM_TransactionPage(driver)
			.NavigatetoAllPortfolio()
			.NavigatetoLBPortfolio("WithDraw")
			.clickOnWithDrawButtonPFD()			
			.selectInvestScorceARBAccounts("ARB Accounts", "WithDraw", "ARB Account - SAR","0")
			.EnterTransactionAmount("WithDraw")
			.clickOnTransferCashButton();
			//TODO : System is not allowiong to complete the withdraw
			/*.clickOnConfirmButton()
			.EnterOTP("Actual")
			.ValidateTransaction("WithDraw");			*/
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash",
					"Error on WithdrawCash : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
