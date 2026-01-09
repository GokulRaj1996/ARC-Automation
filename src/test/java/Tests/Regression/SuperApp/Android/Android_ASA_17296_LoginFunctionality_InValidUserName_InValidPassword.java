package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Android_ASA_17296_LoginFunctionality_InValidUserName_InValidPassword extends BaseTest {

	ReportManager ReportManager;
	LoginPage loginpage;

	@Parameters({ "loginname", "password" })
	@Test(description="Integration | Login | validate Biometric login activation functionality with valid user name/NIN & invalid Password")
	public void Validate_BioMetric_with_invalid_credential(String loginname , String password) {

		ReportManager = new ReportManager(driver);
		loginpage=new LoginPage(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_ASA_17296_LoginFunctionality_InValidUserName_InValidPassword",scriptname);
			loginpage.switchToSIT();
			loginpage.switchLanguage();
			loginpage.enterUsername_Android("Autom01sds");
			loginpage.enterPassword_Android("Asd1232cv3");
			loginpage.loginAndroid();
			loginpage.verifyErrorMessageLogin("Username/NIN or Password is incorrect. Please try again");
			BaseTest.executionStatus="Success";
			ReportManager.LogResult("micPass", "LoginFunctionality_InValidUserName_InValidPassword", "LoginFunctionality_InValidUserName_InValidPassword");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.TestCaseExecutiveSummary();
		}
	}
}


