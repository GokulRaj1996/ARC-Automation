package Tests.Android.UCM;


import Pages.Regression.UCM.Android.UCM_TransactionPage;
import Pages.Superapp.Android.SettingsPage;
import Pages.Superapp.Android.TopBar;
import Pages.Superapp.Android.TradersModePage_SP24;
import Pages.UCM.Android.TradersModePage_PortfolioPage;
import Pages.UCM.Android.UCM_6667_InternalTransfer_LB_AM;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_UCM_37921_LightMode_InternalTransfer_LB_AM extends BaseTest {

	UCM_6667_InternalTransfer_LB_AM InternalTransfer_LB_AM;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void verify_InternalTransfer_LB_AM() {
		
		InternalTransfer_LB_AM = new UCM_6667_InternalTransfer_LB_AM(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_37921_verify_LightMode_IntTransferLB_AM", scriptname);
		new TopBar(driver).checkAndEnableLiteMode();
			new TradersModePage_SP24(driver).clickOnPortfolioBtn();
			new TradersModePage_PortfolioPage(driver).clickOnTransferButton();
			new UCM_TransactionPage(driver).clickOnWithdraw_InternalTransfer()
					.clickOnAddCashSourceAndSelectSRCAccount("Internal Transfer", "LB", "None")
					.clickOnAddCashDestinationAndSlectDestAccount("Internal Transfer", "Investment Funds Portfolios", "None", "None")
					.EnterTransactionAmount("Internal Transfer")
					.clickOnTransferCashButton()
					.clickOnConfirmButton()
					.EnterOTP("Actual");
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "InternalTransfer_LB_AM",
					"Error on Android_UCM_37921_verify_LightMode_IntTransferLB_AM: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
