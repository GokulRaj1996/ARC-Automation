package Tests.Regression.UCM.Android;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class Android_UCM_6796_AddCash_Visa_IB_AED extends BaseTest {

	UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void AddCash_Visa_IB_AED() {
		
		UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_6796_AddCash_Visa_IB_AED",scriptname);
			//UCMTransactionMasterPage.UCM_Tranactions("PortFolioDashboard","WithDraw", "LB", "Beneficiaries", "NonARB", "Actual","NA");
			new UCM_TransactionPage(driver)
			.clickOnAddCashButton()
			.selectTheDestinationCards("Credit Card / Mada", "AddCash", "Visa","2")
			.EnterTransactionAmount("AddCash")
			.selectTheDestinationInternationalPortfolios("International Portfolios", "AddCash", "AED")
			.clickOnTransferCashButton()
			.clickOnConfirmButton();
			//.EnterOTP("CVV");
			//TODO:
			//.ValidateTransaction("AddCash");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash",
					"Error on WithdrawCash : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
