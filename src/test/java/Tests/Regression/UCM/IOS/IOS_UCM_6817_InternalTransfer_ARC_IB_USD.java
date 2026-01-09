package Tests.Regression.UCM.IOS;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class IOS_UCM_6817_InternalTransfer_ARC_IB_USD extends BaseTest {

	UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void InternalTransfer_ARC_IB_USD() {
		
		UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("IOS_UCM_6817_InternalTransfer_ARC_IB_USD",scriptname);
			//UCMTransactionMasterPage.UCM_Tranactions("SuperAppDashboard","InternalTransfer", "ARC", "International Portfolios", "Portfolio1", "None","EUR");
			new UCM_TransactionPage(driver)
			.clickOnInternalTransferButton()
			.selectTheSourceARC("InternalTransfer")
			.EnterTransactionAmount("InternalTransfer")
			.selectTheDestinationInternationalPortfolios("International Portfolios", "InternalTransfer", "usd")
			.clickOnTransferCashButton()
			.clickOnConfirmButton()
			.EnterOTP("None")
			.ValidateTransaction("InternalTransfer");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash",
					"Error on WithdrawCash : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
