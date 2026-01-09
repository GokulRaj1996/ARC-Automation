package Tests.Regression.UCM.IOS;

import Tests.BaseTest;
import org.testng.annotations.Test;
import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class IOS_UCM_6731_Withdraw_ARC_ARB extends BaseTest {

	UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("IOS_UCM_6731_Withdraw_ARC_ARB",scriptname);
			//UCMTransactionMasterPage.UCM_Tranactions("SuperAppDashboard","WithDraw", "ARC", "Beneficiaries", "ARB", "Actual","NA");
			new UCM_TransactionPage(driver)
			.clickOnWithDrawButton()
			.selectTheSourceARC("WithDraw")
			.EnterTransactionAmount("WithDraw")
			.selectTheDestinationBeneficiaries("Beneficiaries", "WithDraw", "ARB","1")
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
