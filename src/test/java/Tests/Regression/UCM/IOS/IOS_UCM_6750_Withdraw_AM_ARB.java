package Tests.Regression.UCM.IOS;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class IOS_UCM_6750_Withdraw_AM_ARB extends BaseTest {

	UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void Withdraw_AM_ARB() {
		
		UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("IOS_UCM_6750_Withdraw_AM_ARB",scriptname);
			//UCMTransactionMasterPage.UCM_Tranactions("SuperAppDashboard","WithDraw", "AM", "ARB Accounts", "ARB Account - SAR", "Actual","NA");
			new UCM_TransactionPage(driver)
			.clickOnWithDrawButton()
			.selectTheSourceAM("WithDraw")
			.selectThePortfolio("WithDraw")
			.EnterTransactionAmount("WithDraw")
			.selectTheDestinationARBAccounts("ARB Accounts", "WithDraw", "ARB Account - SAR","0")
			.clickOnWithDrawCashButton()
			.clickOnConfirmButton()
			.EnterOTP("Actual")
			.ValidateTransaction("WithDraw");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash",
					"Error on WithdrawCash : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
