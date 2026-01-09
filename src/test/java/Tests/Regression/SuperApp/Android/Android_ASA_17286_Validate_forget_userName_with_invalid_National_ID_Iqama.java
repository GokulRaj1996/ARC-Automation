package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.LoginPage;
import Pages.Superapp.Android.PasswordPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Android_ASA_17286_Validate_forget_userName_with_invalid_National_ID_Iqama extends BaseTest {

	ReportManager ReportManager;
	LoginPage loginpage;
	HomePage homepage;
	@Parameters({ "nationalid", "mobileNumber" })
	@Test(description="Integration || Login || Validate forget password functionality with invalid National ID/Iqama No. & invalid mobile number || Android View")
	public void Validate_BioMetric_with_invalid_credential(String nationalid , String mobileNumber) {
		ReportManager = new ReportManager(driver);
		loginpage=new LoginPage(driver);
		homepage = new HomePage(driver);
		//PasswordPage passwordPage = new PasswordPage(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Validate_forget_MPIN_functionality_with_valid_password", scriptname);
			loginpage.switchToSIT();
			loginpage.switchLanguage();
			loginpage.enterUsername_Android("TestAuto388");
			loginpage.enterPassword_Android("Target@123");
			loginpage.clickActivateMPIN();
			loginpage.TypeMPIN("12345");
			loginpage.confirmMPIN("12345");
			loginpage.clickNoBiometric();
			// homepage.clickSkip();
			ReportManager.clickSkip();
			homepage.logout();
			loginpage.forgotMPIN();
			loginpage.valid_recoveryMPIN("Target@123");
			loginpage.newMPIN("326326");
			loginpage.confirm_new_MPIN("326326");
			//homepage.validate_avatar();
			BaseTest.executionStatus = "Success";
			ReportManager.LogResult("micPass", "Validate_forget_MPIN_functionality_with_valid_passwor", "Validate_forget_MPIN_functionality_with_valid_passwor");
			ReportManager.navigatetoHome();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify forget username Correct user name and invalid national id and valid mobile number",
					"Verify forgot user name with invaluid user name and invaluid password /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}


