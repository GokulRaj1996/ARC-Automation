package Tests.IOS.SuperApp.SuperAppOutDatedTCs;

import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_16403_Saudi_Markets_Check_If_the_user_saves_a_preferred_portfolio_IOS_view;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class IOS_ASA_16403_Saudi_Markets_Saved_Prefered_Portfolio extends BaseTest {
	SuperAppLogin superapplogin;
	ASA_16403_Saudi_Markets_Check_If_the_user_saves_a_preferred_portfolio_IOS_view save_prefered_portfolio;

	@Test(priority = 1)
	  public void user_saves_prefered_portfolio() {

		superapplogin = new SuperAppLogin(driver);
		save_prefered_portfolio= new ASA_16403_Saudi_Markets_Check_If_the_user_saves_a_preferred_portfolio_IOS_view(driver);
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

