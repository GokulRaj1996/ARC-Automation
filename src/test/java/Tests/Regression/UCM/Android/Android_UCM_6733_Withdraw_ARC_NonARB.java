package Tests.Regression.UCM.Android;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class Android_UCM_6733_Withdraw_ARC_NonARB extends BaseTest {

	UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void Withdraw_ARC_NonARB() {
		
		UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_6733_Withdraw_ARC_NonARB",scriptname);
			//UCMTransactionMasterPage.UCM_Tranactions("SuperAppDashboard","WithDraw", "ARC", "Beneficiaries", "NonARB", "Actual","NA");
			new UCM_TransactionPage(driver)
			.clickOnWithDrawButton()
			.selectTheSourceARC("WithDraw")
			.EnterTransactionAmount("WithDraw")
			.selectTheDestinationBeneficiaries("Beneficiaries", "WithDraw", "0","0")
			.clickOnWithDrawCashButton()
			.clickOnConfirmButton()
			.EnterOTP("Actual")
			.ValidateTransaction("WithDraw");
			BaseTest.executionStatus="Success";
			//TODO : System is not allowing to complete Last step

			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash",
					"Error on WithdrawCash : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
