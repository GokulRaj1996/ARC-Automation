package Tests.Regression.UCM.IOS;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class IOS_UCM_7022_InternalTransfer_LB_IB_QAR_PortfolioDashboard extends BaseTest {

	UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void InternalTransfer_LB_IB_QAR_PortfolioDashboard() {
		
		UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("IOS_UCM_7021_InternalTransfer_LB_IB_QAR_PortfolioDashboard.java",scriptname);
			//UCMTransactionMasterPage.UCM_Tranactions("SuperAppDashboard","InternalTransfer", "AM", "Al Rajhi Capital Account", "Portfolio1", "None","NA");
			new UCM_TransactionPage(driver)
			.ClickonDiscoverMenu()
			.SelectLBMYPortfolio()
			.SwipetheScreenIOS("UP")
			.TaponPortfolioLB()
			.TaponInternalTransferLB()
			.selectTheDestinationInternationalPortfolios("International Portfolios", "InternalTransfer", "qar")
			.EnterTransactionAmount("InternalTransfer")
			.clickOnTransferCashButton()
			.clickOnConfirmButton()
			.ValidateTransaction("InternalTransfer");		
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash",
					"Error on WithdrawCash : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
