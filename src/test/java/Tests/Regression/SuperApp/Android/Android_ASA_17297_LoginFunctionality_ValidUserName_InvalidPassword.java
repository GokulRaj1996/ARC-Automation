package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Android_ASA_17297_LoginFunctionality_ValidUserName_InvalidPassword extends BaseTest {

	ReportManager ReportManager;
	LoginPage loginpage;

	@Parameters({ "loginname", "password" })
	@Test(description="Integration | Login | validate Biometric login activation functionality with valid user name/NIN & invalid Password")
	public void Validate_BioMetric_with_invalid_credential(String loginname , String password) {
		ReportManager = new ReportManager(driver);
		loginpage=new LoginPage(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_ASA_17297_validate_Biometric_login_activation_functionality_valid_user_name",scriptname);
			loginpage.switchToSIT();
			loginpage.switchLanguage();
			loginpage.enterUsername_Android("Testauto388");
			loginpage.enterPassword_Android("Target@1234");
			loginpage.loginAndroid();
			loginpage.verifyErrorMessageLogin("Username/NIN or Password is incorrect. Please try again");
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify Login with Bio Metric Correct user name and invalid Password",
					"Verify_BioMetric_Login with invalid password: /n" + e.getMessage());
			e.printStackTrace();

		}
	}
}


