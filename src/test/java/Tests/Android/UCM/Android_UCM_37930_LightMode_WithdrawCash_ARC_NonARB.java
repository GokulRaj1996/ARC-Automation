package Tests.Android.UCM;


import Pages.Regression.UCM.Android.UCM_TransactionPage;
import Pages.Superapp.Android.SettingsPage;
import Pages.Superapp.Android.TopBar;
import Pages.Superapp.Android.TradersModePage_SP24;
import Pages.UCM.Android.TradersModePage_PortfolioPage;
import Pages.UCM.Android.UCM_6575_WithdrawCash_ARC_ARB;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_UCM_37930_LightMode_WithdrawCash_ARC_NonARB extends BaseTest {

	UCM_6575_WithdrawCash_ARC_ARB WithdrawCash_ARC_ARB;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_NonARB() {
		
		WithdrawCash_ARC_ARB = new UCM_6575_WithdrawCash_ARC_ARB(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_37930_verify_LightMode_WithDraw_ARC_NonARB", scriptname);
			new TopBar(driver).checkAndEnableLiteMode();
			new TradersModePage_SP24(driver).clickOnPortfolioBtn();
			new TradersModePage_PortfolioPage(driver).clickOnTransferButton();
			new UCM_TransactionPage(driver).clickOnWithdraw_InternalTransfer()
					.clickOnAddCashSourceAndSelectSRCAccount("Witdraw", "ARC", "None")
					.clickOnAddCashDestinationAndSlectDestAccount("WithDraw", "NonARB", "None", "None")
					.EnterTransactionAmount("Internal Transfer")
					.clickOnTransferCashButton()
					.clickOnConfirmButton()
					.EnterOTP("Actual");
			BaseTest.executionStatus="Success";
			Report.ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			Report.ReportManager.LogResult("micFail", "WithdrawCash_ARC_ARB",
					"Error on Android_UCM_37930_verify_LightMode_WithDraw_ARC_NonARB: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
