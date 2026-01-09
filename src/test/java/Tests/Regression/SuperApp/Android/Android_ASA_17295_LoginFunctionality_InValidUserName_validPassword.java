package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Android_ASA_17295_LoginFunctionality_InValidUserName_validPassword extends BaseTest {

	private static final Logger log = LoggerFactory.getLogger(Android_ASA_17295_LoginFunctionality_InValidUserName_validPassword.class);
	ReportManager ReportManager;
	LoginPage loginpage;

	@Test(description="Integration | Login | validate Biometric login activation functionality with valid user name/NIN & invalid Password")
	public void verifyLloginErrorMessage() {
		ReportManager = new ReportManager(driver);
		loginpage=new LoginPage(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_ASA_17295_LoginFunctionality_InValidUserName_validPassword",scriptname);
			loginpage.switchToSIT();
			loginpage.switchLanguage();
			loginpage.enterUsername_Android("Autom01sds");
			loginpage.enterPassword_Android("Asd12323");
			loginpage.loginAndroid();
			loginpage.verifyErrorMessageLogin("Username/NIN or Password is incorrect. Please try again");
			BaseTest.executionStatus="Success";
			ReportManager.LogResult("micPass", "LoginFunctionality_InValidUserName_validPassword", "LoginFunctionality_InValidUserName_validPassword");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify Login with  InCorrect user name and Correct Password",
					"Verify_BioMetric_Login with valid password: /n" + e.getMessage());
			e.printStackTrace();

		}
	}
}


