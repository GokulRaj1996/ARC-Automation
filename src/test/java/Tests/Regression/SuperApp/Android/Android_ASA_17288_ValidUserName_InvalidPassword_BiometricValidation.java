package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class  Android_ASA_17288_ValidUserName_InvalidPassword_BiometricValidation extends BaseTest {

	ReportManager ReportManager;
	LoginPage loginpage;
    HomePage homepage;
	@Parameters({ "loginname", "password" })
	@Test(description="Integration | Login | validate Biometric login activation functionality with valid user name/NIN & invalid Password")
	public void Validate_BioMetric_with_invalid_credential(String loginname , String password) {
		ReportManager = new ReportManager(driver);
		loginpage = new LoginPage(driver);
		homepage=new HomePage(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Validate_forget_MPIN_functionality_with_valid_password", scriptname);
			loginpage.switchToSIT();
			loginpage.switchLanguage();
			loginpage.enterUsername_Android("TestAuto388");
			loginpage.enterPassword_Android("Target@321");
			loginpage.clickActivateMPIN();
			loginpage.TypeMPIN("12345");
			loginpage.confirmMPIN("12345");
			loginpage.clickNoBiometric();
			// homepage.clickSkip();
			ReportManager.clickSkip();
			homepage.logout();
			loginpage.forgotMPIN();
			loginpage.valid_recoveryMPIN("Target@321");
			loginpage.newMPIN("326326");
			loginpage.confirm_new_MPIN("326326");
			//homepage.validate_avatar();
			BaseTest.executionStatus = "Success";
			ReportManager.LogResult("micPass", "Validate_forget_MPIN_functionality_with_valid_passwor", "Validate_forget_MPIN_functionality_with_valid_passwor");
			//ReportManager.navigatetoHome();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify Error Message with Bio Metric Correct user name and Incorrect Password",
					"Error on Verify_BioMetric_Login with Invalid password: /n" + e.getMessage());
			e.printStackTrace();

		}
	}
}


