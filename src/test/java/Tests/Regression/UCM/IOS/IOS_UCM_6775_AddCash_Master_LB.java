package Tests.Regression.UCM.IOS;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class IOS_UCM_6775_AddCash_Master_LB extends BaseTest {

	UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void AddCash_Master_LB() {
		
		UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("IOS_UCM_6775_AddCash_Master_LB",scriptname);
			//UCMTransactionMasterPage.UCM_Tranactions("PortFolioDashboard","WithDraw", "LB", "Beneficiaries", "NonARB", "Actual","NA");
			new UCM_TransactionPage(driver)
			.clickOnAddCashButton()
			.selectTheDestinationCards("Credit Card / Mada", "AddCash", "Master","0")	
			.EnterTransactionAmount("AddCash")
			//.selectTheDestinationInternationalPortfolios("International Portfolios", "AddCash", "SAR")
			.selectTheDestinationSaudiMarketPortfolios("Saudi Market Portfolios","AddCash")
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
