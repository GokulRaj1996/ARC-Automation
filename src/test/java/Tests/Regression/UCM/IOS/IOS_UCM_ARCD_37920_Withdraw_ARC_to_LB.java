package Tests.Regression.UCM.IOS;

import Pages.Regression.UCM.Android.UCM_Transaction_MasterPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.PortfoliosPage;
import Pages.Superapp.IOS.Profile_SettingsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_UCM_ARCD_37920_Withdraw_ARC_to_LB extends BaseTest {

	UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("IOS_ARCD_Withdraw_ARC_to_Non_ARB",scriptname);
			new TopBar(driver)
					.checkAndEnableLiteMode()
					.selectProductTraderOption("saudi market");
			new Footer(driver).clickOnPorfolios();
			new PortfoliosPage(driver)
					.clickOnTransferSM()
					.clickOnTrans_withdraw()
					.clickOnsourceTrader()
					.selectSource("ARCaccount")
					.selectDest("saudhiPortfolio")
					.enterTransferAmount()
					.clickOnDone()
					.clickOnTransferTrade()
					.clickOncorfirmTransferTrade()
					.validateTransferSuccessTxt("successfully")
					.clickOnDoneButton();
            new ReportManager(driver).closeSurvey();
			new TopBar(driver)
					.checkAndDisableLiteMode();
			BaseTest.executionStatus = "Success";
			new Footer(driver).clickOnHome();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "IOS_ARCD_Withdraw_ARC_to_Non_ARB",
					"Error on IOS_ARCD_Withdraw_ARC_to_Non_ARB : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
