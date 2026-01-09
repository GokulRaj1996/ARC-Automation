package Tests.Android.Sanity;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.SaudiPortfolioPage;
import Pages.Superapp.Android.TradableRightsPage;
import Pages.Superapp.IOS.SuperAppLogin;
import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_16302_Verify_Tradeable_Rights;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_16302_Verify_Tradeable_Rights extends BaseTest {

	ReportManager ReportManager;
	ASA_16302_Verify_Tradeable_Rights viewtradeablerights;
	DiscoverPage discoverPage;
	SaudiPortfolioPage saudiPortfolioPage;
	Footer footer;
	TradableRightsPage tradableRightsPage;
	@Test(priority = 1)
	public void VerifyTradeableRights() {
		discoverPage = new DiscoverPage(driver);
		saudiPortfolioPage = new SaudiPortfolioPage(driver);
		footer = new Footer(driver);
		tradableRightsPage=new TradableRightsPage(driver);
		ReportManager=new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();

		try {
			ReportManager.CreateResultFile("Regression_ASA_16302_TradableRights", scriptname);
			footer.clickOnDiscover();
			discoverPage.click_SM_Portfolio();
			saudiPortfolioPage.selectPortfolio()
					.clcikthreeDotbutton()
					.selectTradableRights();
			tradableRightsPage.verifyTradableRightsScreenDisplay();
			BaseTest.executionStatus="Success";
			//ReportManager.navigatetoHome();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify_Tradeable_Rights",
					"Error on Verify_Tradeable_Rights: /n" + e.getMessage());
			e.printStackTrace();

		}
	}

}
