package Tests.Regression.UCM.IOS;

import Pages.Regression.UCM.Android.UCM_Transaction_MasterPage;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_UCM_ARCD_37939_Add_cash__Card_to_ARC extends BaseTest {

	UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void Add_cash__Card_to_ARC() {
		
		UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("IOS_UCM_ARCD_37939_Add_cash__Card_to_ARC",scriptname);
            new TopBar(driver)
                    .checkAndEnableLiteMode()
                    .selectProductTraderOption("saudi market");
			new Footer(driver).clickOnPorfolios();
			new PortfoliosPage(driver)
					.clickOnTransferSM()
					.clickOnAddCash()
					.clickOnsourceTrader()
					.selectSource("Cards")
					.selectDest("ARCaccount")
					.enterTransferCardAmount()
					.clickOnTransferTrade()
					.clickOncorfirmTransferTrade();
			new CashTransfersPage(driver)
					.enterCVV()
					.enterpageOTP()
					.validateOnSuccessTxt("successfully")
					.clickOnDoneBtn();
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
