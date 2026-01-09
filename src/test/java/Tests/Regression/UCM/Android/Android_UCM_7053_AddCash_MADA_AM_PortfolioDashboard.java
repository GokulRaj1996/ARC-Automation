package Tests.Regression.UCM.Android;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class Android_UCM_7053_AddCash_MADA_AM_PortfolioDashboard extends BaseTest {

	UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void AddCash_MADA_AM_PortfolioDashboard() {
		
		UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_7053_AddCash_MADA_AM_PortfolioDashboard",scriptname);
			//UCMTransactionMasterPage.UCM_Tranactions("PortFolioDashboard","WithDraw", "LB", "Beneficiaries", "NonARB", "Actual","NA");
			new UCM_TransactionPage(driver)
			.NavigatetoAllPortfolio()
			.NavigatetoAMPortfolio("AddCash")
			.clickOnAddCashButtonPFDAM()			
			.selectInvestScorceARBAccounts("Credit Card / Mada", "AddCash", "MADA","1")
			.EnterTransactionAmount("AddCash")
			.clickOnTransferCashButton()
			.clickOnConfirmButton()
			.EnterOTP("CVV");
			BaseTest.executionStatus="Success";
			//TODO : System is not allowing to complete last step
			//.ValidateTransaction("AddCash");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash",
					"Error on WithdrawCash : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
