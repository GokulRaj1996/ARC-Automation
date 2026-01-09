package Tests.Android.Sanity;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_13042_Saudi_Markets_Check_If_the_user_saves_a_preferred_portfolio_the_appremembers_this_choice_for_future_sessions;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;

public class Android_ASA_13042_Saudi_Markets_Check_If_the_user_saves_a_preferred_portfolio_the_appremembers_this_choice_for_future_sessions extends BaseTest {
	SuperAppLogin superapplogin;
	ASA_13042_Saudi_Markets_Check_If_the_user_saves_a_preferred_portfolio_the_appremembers_this_choice_for_future_sessions save_prefered_portfolio;
	

	@Test(priority = 1)
	  public void user_saves_prefered_portfolio() {

		superapplogin = new SuperAppLogin(driver);
		save_prefered_portfolio= new ASA_13042_Saudi_Markets_Check_If_the_user_saves_a_preferred_portfolio_the_appremembers_this_choice_for_future_sessions(driver);
		String scriptname = this.getClass().getSimpleName();
	
		try {
			ReportManager.CreateResultFile("User Saves a prefered portfolio",scriptname);
			// superapplogin.appLogin();;
			save_prefered_portfolio.saudi_market_saved_prefered_portfolio();
			 ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Save Prefered Portfolio",
					"Error on Save Prefered Portfolio: /n" + e.getMessage());
			e.printStackTrace();

		}
	}
	
	}

