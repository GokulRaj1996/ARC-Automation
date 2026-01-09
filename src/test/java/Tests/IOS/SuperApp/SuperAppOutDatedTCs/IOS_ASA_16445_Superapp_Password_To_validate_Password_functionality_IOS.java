package Tests.IOS.SuperApp.SuperAppOutDatedTCs;

import Tests.BaseTest;
import org.testng.annotations.Test;


//import Pages.ASA_12563_International_Brokerage_Portfolio_To_verify_the_functionality_of_portfolio_from_home_screen;
import Pages.Superapp.SanityPages.ASA_16445_Superapp_Password_To_validate_Password_functionality_IOS;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;

public class IOS_ASA_16445_Superapp_Password_To_validate_Password_functionality_IOS extends BaseTest {
	SuperAppLogin superapplogin;
	ASA_16445_Superapp_Password_To_validate_Password_functionality_IOS change_password;

	@Test(priority = 1)
	  public void changepassword() {

		superapplogin = new SuperAppLogin(driver);
		change_password= new ASA_16445_Superapp_Password_To_validate_Password_functionality_IOS(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Validate the font size",scriptname);
			// superapplogin.appLogin();;
			change_password.changepassword_ios();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Change Password",
					"Error in Change password: /n" + e.getMessage());
			e.printStackTrace();

		}
	}
}
