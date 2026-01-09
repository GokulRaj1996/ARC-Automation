package Tests.Android.Sanity;

import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_12558_IB_Buy_Sell_MarketOrder_SideMenu;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_12558_IB_Buy_Sell_MarketOrder_SideMenu extends BaseTest {

	SuperAppLogin superapplogin;
	ASA_12558_IB_Buy_Sell_MarketOrder_SideMenu IBBuySellSideMenu;
	ReportManager ReportManager;
	
	@Test(priority = 1)
	public void VerifyTradeableRights() {
		superapplogin = new SuperAppLogin(driver);
		IBBuySellSideMenu = new ASA_12558_IB_Buy_Sell_MarketOrder_SideMenu(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Verify_IB_BuySell_SideMenu",scriptname);
			IBBuySellSideMenu.IBBuySellMarketOrderSideMenu();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify_IB_BuySell_SideMenu",
					"Error on Verify_IB_BuySell_SideMenu: /n" + e.getMessage());
			e.printStackTrace();

		}
	}

}
