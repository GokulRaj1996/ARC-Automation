package Tests.Android.Sanity;

import org.testng.annotations.Test;


//import Pages.ASA_12563_International_Brokerage_Portfolio_To_verify_the_functionality_of_portfolio_from_home_screen;
import Pages.Superapp.SanityPages.ASA_16446_Reset_password_android;
import Pages.Superapp.Android.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_16392_Change_Password extends BaseTest {

	SuperAppLogin superapplogin;
	ASA_16446_Reset_password_android change_password;
	ReportManager ReportManager;
	@Test(priority = 1)
	  public void changepassword() {
		ReportManager=new ReportManager(driver);
		superapplogin =new SuperAppLogin(driver);
		change_password=new ASA_16446_Reset_password_android(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("ASA_16392_ChangePassword",scriptname);
			// superapplogin.appLogin();;
			change_password.changepassword_android();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASA_16392_ChangePassword",
					"Error in ASA_16392_ChangePassword: /n" + e.getMessage());
			e.printStackTrace();

		}
	}
}
