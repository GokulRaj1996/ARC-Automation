package Tests.Regression.UCM.IOS;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class IOS_UCM_6799_AddCash_Visa_IB_KWD extends BaseTest {

	UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void AddCash_Visa_IB_KWD() {
		
		UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("IOS_UCM_6799_AddCash_Visa_IB_KWD",scriptname);
			//UCMTransactionMasterPage.UCM_Tranactions("PortFolioDashboard","WithDraw", "LB", "Beneficiaries", "NonARB", "Actual","NA");
			new UCM_TransactionPage(driver)
			.clickOnAddCashButton()
			.selectTheDestinationCards("Credit Card / Mada", "AddCash", "Visa","2")			
			.EnterTransactionAmount("AddCash")
			.selectTheDestinationInternationalPortfolios("International Portfolios", "AddCash", "kwd")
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
