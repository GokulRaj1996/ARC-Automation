package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Android_ASA_17289_InalidUserName_validPassword_BiometricValidation extends BaseTest {

	ReportManager ReportManager;
	LoginPage loginpage;

	@Parameters({ "loginname", "password" })
	@Test(description="Android_ASA_17287_ValidUserName_InvalidPassword_BiometricValidation")
	public void Validate_BioMetric_with_invalid_credential(String loginname , String password) {

		ReportManager = new ReportManager(driver);
		loginpage=new Pages.Superapp.Android.LoginPage(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_ASA_17287_ValidUserName_InvalidPassword_BiometricValidation",scriptname);
			loginpage.switchToSIT();
			loginpage.switchLanguage();
			loginpage.enterUsername_Android("Autom019s");
			loginpage.enterPassword_Android("Asd12323");
			loginpage.clickActivateBiometrics();
			loginpage.pass_biometric();
			BaseTest.executionStatus="Success";
			ReportManager.LogResult("micPass", "ValidUserName_InvalidPassword_BiometricValidation", "ValidUserName_InvalidPassword_BiometricValidation");
			//loginpage.verifyErrorMessage("Kindly Activate Biometric from your device to enable Biometric Login\n");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify Error Message with Bio Metric Correct user name and Incorrect Password",
					"Error on Verify_BioMetric_Login with Invalid password: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}


