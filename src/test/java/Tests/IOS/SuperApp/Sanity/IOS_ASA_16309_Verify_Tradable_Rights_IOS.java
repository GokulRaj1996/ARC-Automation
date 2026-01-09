package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradableRightsPage;
import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_16309_Verify_Tradeable_RightsIOS;
import Report.ReportManager;
import Tests.BaseTest;

public class IOS_ASA_16309_Verify_Tradable_Rights_IOS extends BaseTest {
	
	@Test(priority = 1,groups = {"sanity"})
	public void VerifyTradeableRights() throws Exception {
		try {
		String scriptName = this.getClass().getSimpleName();
		ReportManager.CreateResultFile("IOS_ASA_16309_Verify_Tradable_Rights_IOS", scriptName);
		new Footer(driver).clickOnDiscover();
		new DiscoverPage(driver).clickOnTradableRights();
		new TradableRightsPage(driver).selectTradableStock(0)
				.enterQty(1)
				.clickOnSubscribe()
				.clickOnViewTradableRights();
		new TopBar(driver).clickOnBackBtn();
		new Footer(driver).clickOnHome();
		BaseTest.executionStatus = "Success";
		ReportManager.TestCaseExecutiveSummary();
    	} catch (Exception e) {
    		ReportManager.LogResult("micFail","IOS_ASA_16309_Verify_Tradable_Rights_IOS","Error on Verify ReInvest Dividend Button: /n"+e.getMessage());
			e.printStackTrace();
			
		}

	}

}
