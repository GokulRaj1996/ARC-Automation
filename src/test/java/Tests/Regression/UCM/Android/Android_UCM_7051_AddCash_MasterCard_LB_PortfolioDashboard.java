package Tests.Regression.UCM.Android;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class Android_UCM_7051_AddCash_MasterCard_LB_PortfolioDashboard extends BaseTest {

	UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void AddCash_MasterCard_LB_PortfolioDashboard() {
		
		UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_7051_AddCash_MasterCard_LB_PortfolioDashboard",scriptname);
			//UCMTransactionMasterPage.UCM_Tranactions("PortFolioDashboard","WithDraw", "LB", "Beneficiaries", "NonARB", "Actual","NA");
			new UCM_TransactionPage(driver)
			.NavigatetoAllPortfolio()
			.NavigatetoLBPortfolio("AddCash")
			.clickOnAddCashButtonPFD()			
			.selectTheDestinationCards("Credit Card / Mada", "AddCash", "Master","0")
			.EnterTransactionAmount("AddCash")
			.clickOnTransferCashButton()
			.clickOnConfirmButton()
			.EnterOTP("CVV")
			.ValidateTransaction("AddCash");	
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash",
					"Error on WithdrawCash : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
