package Tests.IOS.SuperApp.SuperAppOutDatedTCs;

import org.testng.annotations.Test;


//import Pages.ASA_12563_International_Brokerage_Portfolio_To_verify_the_functionality_of_portfolio_from_home_screen;
import Pages.Superapp.SanityPages.ASA_16977_IF_To_validate_Invest_functionality_Subscribe_LR;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class IOS_ASA_16977_IF_To_validate_Invest_functionality_Subscribe_LR extends BaseTest {
	SuperAppLogin superapplogin;
	ASA_16977_IF_To_validate_Invest_functionality_Subscribe_LR invest_functionality_new;

	@Test(priority = 1)
	  public void changepassword() {

		superapplogin = new SuperAppLogin(driver);
		invest_functionality_new= new ASA_16977_IF_To_validate_Invest_functionality_Subscribe_LR(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Validate the font size",scriptname);
			// superapplogin.appLogin();;
			invest_functionality_new.validate_invest_funct();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASA_16977_IF_To_validate_Invest_functionality_Subscribe_LR",
					"Error in ASA_16977_IF_To_validate_Invest_functionality_Subscribe_LR /n" + e.getMessage());
			e.printStackTrace();

		}
	}
}
