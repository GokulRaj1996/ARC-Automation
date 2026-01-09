package Tests.Android.Sanity;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17256_validate_MPIN_with_valid_credential extends BaseTest {
    ReportManager ReportManager;
    LoginPage loginpage;
    HomePage homepage;

    @Test(description = "Integration || Login || Validate forget MPIN functionality with valid password and sequence number of series || Android View")
    public void Validate_MPIN_with_valid_credential() {

        ReportManager = new ReportManager(driver);
        loginpage = new LoginPage(driver);
        homepage = new HomePage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Validate_forget_MPIN_functionality_with_valid_password", scriptname);
            loginpage.switchToSIT();
            loginpage.switchLanguage();
            loginpage.enterUsername_Android("TestAuto472");
            loginpage.enterPassword_Android("Target@123");
            loginpage.clickActivateMPIN();
            loginpage.TypeMPIN("12345");
            loginpage.confirmMPIN("12345");
            new Pages.Superapp.IOS.LoginPage(driver).enterOtp();
           // homepage.clickSkip();
            Report.ReportManager.clickSkip();
            homepage.logout();
            loginpage.forgotMPIN();
            loginpage.valid_recoveryMPIN("Target@123");
            loginpage.newMPIN("326326");
            loginpage.confirm_new_MPIN("326326");
            homepage.validate_avatar();
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Validate_forget_MPIN_functionality_with_valid_passwor", "Validate_forget_MPIN_functionality_with_valid_passwor");
            // Report.ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verif_Login_with_valid_MPIN",
                    "Error on Validate forget MPIN functionality with valid password: /n" + e.getMessage());
            e.printStackTrace();

        }


    }
}