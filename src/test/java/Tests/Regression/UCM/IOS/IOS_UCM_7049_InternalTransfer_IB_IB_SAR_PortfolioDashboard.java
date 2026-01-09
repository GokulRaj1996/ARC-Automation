package Tests.Regression.UCM.IOS;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class IOS_UCM_7049_InternalTransfer_IB_IB_SAR_PortfolioDashboard extends BaseTest {

	UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void InternalTransfer_IB_IB_SAR_PortfolioDashboard() {
		
		UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("IOS_UCM_7049_InternalTransfer_IB_IB_SAR_PortfolioDashboard",scriptname);
			//UCMTransactionMasterPage.UCM_Tranactions("SuperAppDashboard","InternalTransfer", "AM", "Al Rajhi Capital Account", "Portfolio1", "None","NA");
			Thread.sleep(20000);
			new UCM_TransactionPage(driver)
			.ClickonDiscoverMenu()			
			.SelectIBMYPortfolio()
			.SwipetheScreenIOS("UP")
			//Thread.sleep(10000);
			.TaponPortfolioIB()
			.TaponInternalTransferIB()
			.selectTheDestinationInternationalPortfolios("International Portfolios", "InternalTransfer", "kwd")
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
