package Tests.Android.Sanity;

import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_11590_SaudiMarket_Verify_Action_Menu;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_16376_SaudiMarket_Verify_Action_Menu extends BaseTest {

	SuperAppLogin superapplogin;
	ReportManager ReportManager;
	ASA_11590_SaudiMarket_Verify_Action_Menu verifyActionMenu;
	
	@Test(priority = 1)
	public void VerifySaudiMarketActionMenu() {
		superapplogin = new SuperAppLogin(driver);
		ReportManager = new ReportManager(driver);
		verifyActionMenu = new ASA_11590_SaudiMarket_Verify_Action_Menu(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Verify_Saudi_Market_Action_Menu", scriptname);
			verifyActionMenu.verifyActionMenu();
			BaseTest.executionStatus="Success";
		//	ReportManager.navigatetoHome();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify_Liquidate_Portfolio",
					"Error on Verify_Liquidate_Portfolio: /n" + e.getMessage());
			e.printStackTrace();

		}
	}

}
