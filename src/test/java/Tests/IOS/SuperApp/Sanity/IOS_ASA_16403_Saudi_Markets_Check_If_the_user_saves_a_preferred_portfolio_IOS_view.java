package Tests.IOS.SuperApp.Sanity;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_16403_Saudi_Markets_Check_If_the_user_saves_a_preferred_portfolio_IOS_view;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;

public class IOS_ASA_16403_Saudi_Markets_Check_If_the_user_saves_a_preferred_portfolio_IOS_view extends BaseTest {
	SuperAppLogin superapplogin;
	ASA_16403_Saudi_Markets_Check_If_the_user_saves_a_preferred_portfolio_IOS_view save_prefered_portfolio;

	@Test(priority = 1)
	  public void user_saves_prefered_portfolio() {

		superapplogin = new SuperAppLogin(driver);
		save_prefered_portfolio= new ASA_16403_Saudi_Markets_Check_If_the_user_saves_a_preferred_portfolio_IOS_view(driver);
		String scriptname = this.getClass().getSimpleName();
	
		try {
			ReportManager.CreateResultFile("User_Saves_a_prefered_portfolio",scriptname);
			// superapplogin.appLogin();;
			save_prefered_portfolio.saudi_market_saved_prefered_portfolio();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Save Prefered Portfolio",
					"Error on Save Prefered Portfolio: /n" + e.getMessage());
			e.printStackTrace();

		}
	}
	
	}

