package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.LoginPage;
import Pages.Superapp.Android.HomePage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17253_validate_MPIN_with_Invalid_credential extends BaseTest {
    ReportManager ReportManager;
    LoginPage loginpage;
    HomePage homepage;
    Pages.Superapp.IOS.LoginPage login;

    @Test(description="Integration | Login || Validate forget MPIN functionality with invalid password ")
    public void Validate_MPIN_with_invalid_credential() {

        ReportManager = new ReportManager(driver);
       loginpage=new LoginPage(driver);
        homepage =new HomePage(driver);
        login=new Pages.Superapp.IOS.LoginPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_MPIN_functionality_with_invalid_password",scriptname);
            loginpage.switchToSIT();
            loginpage.switchLanguage();
            loginpage.enterUsername_Android("TestAuto388");
            loginpage.enterPassword_Android("Target@321");
            loginpage.clickActivateMPIN();
            //loginpage.pass_biometric();
            //loginpage.clickYes();
            loginpage.TypeMPIN("12345");
            loginpage.confirmMPIN("12345");
            loginpage.clickNoBiometric();
            //login.enterOtp();
            ReportManager.clickSkip();
            homepage.logout();
            loginpage.forgotMPIN();
            loginpage.Invalid_recoveryMPIN("Test123");
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Verify_MPIN_functionality_with_invalid_password", "Verify_MPIN_functionality_with_invalid_password");
           // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Login_withoutMPIN",
                    "Error on MPIN functionality with invalid password || Android View: /n" + e.getMessage());
            e.printStackTrace();

        }
    }



}
