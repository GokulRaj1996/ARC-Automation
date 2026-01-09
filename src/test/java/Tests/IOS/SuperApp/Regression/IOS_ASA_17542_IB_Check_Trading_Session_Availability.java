package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradePadInternational;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17542_IB_Check_Trading_Session_Availability extends BaseTest {
	
	@Test(priority = 1,groups = {"regression"})
	public void IBTradingSessions() {
		 String scriptname = this.getClass().getSimpleName();
    	try {
    		ReportManager.CreateResultFile("Verify_IB_Trading_Sessions",scriptname);
			new TopBar(driver).checkAndSelectProduct("all products");
			new Footer(driver).clickOnTradeBtn("Global");
			new MarketsPage(driver).selectStock("1");
			new TradePadInternational(driver).clickOnTradingSessionsDrpDwn();
			new TopBar(driver).clickOnBackBtn()
					.clickOnBackBtn();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
    	} catch (Exception e) {
    		ReportManager.LogResult("micFail","Verify_IB_Trading_Sessions","Error on Verify_IB_Trading_Sessions: /n"+e.getMessage());
			e.printStackTrace();
		}

	}

}
