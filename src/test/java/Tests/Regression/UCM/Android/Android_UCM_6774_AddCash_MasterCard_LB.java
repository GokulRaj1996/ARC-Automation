package Tests.Regression.UCM.Android;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class Android_UCM_6774_AddCash_MasterCard_LB extends BaseTest {

	UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void AddCash_MasterCard_ARC() {
		
		UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_6761_AddCash_MasterCard_ARC",scriptname);
			//UCMTransactionMasterPage.UCM_Tranactions("PortFolioDashboard","WithDraw", "LB", "Beneficiaries", "NonARB", "Actual","NA");
			new UCM_TransactionPage(driver)
			.clickOnAddCashButton()
			.selectTheDestinationCards("Credit Card / Mada", "AddCash", "Master","0")
			.EnterTransactionAmount("AddCash")
			.selectTheDestinationSaudiMarketPortfolios("Saudi Market Portfolios", "AddCash")
			.clickOnTransferCashButton()
			.clickOnConfirmButton()
			.EnterOTP("CVV");
			BaseTest.executionStatus="Success";
			//.ValidateTransaction("AddCash");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash",
					"Error on WithdrawCash : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
