package Tests.Regression.UCM.Android;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class Android_UCM_7110_InternalTransfer_IB_JPY_IB_KWD extends BaseTest {

	UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void InternalTransfer_IB_JPY_IB_KWD() {
		
		UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_7110_InternalTransfer_IB_JPY_IB_KWD",scriptname);
			//UCMTransactionMasterPage.UCM_Tranactions("SuperAppDashboard","InternalTransfer", "IB", "International Portfolios", "Portfolio1", "None","KWD");
			new UCM_TransactionPage(driver)
			.clickOnInternalTransferButton()
			.selectTheSourceInternationalPortfolios("International Portfolios","InternalTransfer","JPY")
			.EnterTransactionAmount("InternalTransfer")
			.selectTheDestinationInternationalPortfolios("International Portfolios","InternalTransfer","BHD")
			.clickOnTransferCashButton()
			.clickOnConfirmButton()
			.EnterOTP("None")
			.ValidateTransaction("InternalTransfer");
			;
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash",
					"Error on WithdrawCash : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
