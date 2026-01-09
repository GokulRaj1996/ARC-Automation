package Tests.Android.Sanity;


import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.SettingsPage;
import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_16402_Save_Prefered_Portfolio;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_16402_Save_Prefered_Portfolio extends BaseTest {
	SuperAppLogin superapplogin;
	ASA_16402_Save_Prefered_Portfolio save_prefered_portfolio;
	

	@Test(priority = 1)
	  public void user_saves_prefered_portfolio() {

		superapplogin = new SuperAppLogin(driver);
		save_prefered_portfolio= new ASA_16402_Save_Prefered_Portfolio(driver);
		String scriptname = this.getClass().getSimpleName();
	
		try {
			ReportManager.CreateResultFile("Android_ASA_16402_Save_Prefered_Portfolio",scriptname);
			// superapplogin.appLogin();;
			//save_prefered_portfolio.saudi_market_saved_prefered_portfolio();
			new HomePage(driver).click_avatar_profile();
			new SettingsPage(driver).clickOnPortfolioPreference().verifyOnPortfolio_Preference();
			BaseTest.executionStatus="Success";
			ReportManager.navigatetoHome();
			 ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Save Prefered Portfolio",
					"Error on Save Prefered Portfolio: /n" + e.getMessage());
			e.printStackTrace();

		}
	}
	
	}

