package Tests.Regression.UCM.Android;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class Android_UCM_6756_AddCash_ARB_IB extends BaseTest {

	UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void AddCash_ARB_IB() {
		
		UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_6756_AddCash_ARB_IB",scriptname);
			//UCMTransactionMasterPage.UCM_Tranactions("PortFolioDashboard","WithDraw", "LB", "Beneficiaries", "NonARB", "Actual","NA");
			new UCM_TransactionPage(driver)
			.clickOnAddCashButton()
			.selectInvestScorceARBAccounts("ARB Accounts", "AddCash", "ARB Account - USD","1")
			.EnterTransactionAmount("AddCash")
			.selectTheDestinationInternationalPortfolios("International Portfolios", "AddCash", "SAR")				
			.clickOnTransferCashButton()
			.clickOnConfirmButton()
			.EnterOTP("Actual")
			.ValidateTransaction("AddCash-SuperAppDashboard");	
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash",
					"Error on WithdrawCash : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
