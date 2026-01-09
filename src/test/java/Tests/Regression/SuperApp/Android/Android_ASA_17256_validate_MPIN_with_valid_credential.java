package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.LoginPage;
import Pages.Superapp.Android.HomePage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17256_validate_MPIN_with_valid_credential extends BaseTest {
    ReportManager ReportManager;
    LoginPage loginpage;
    HomePage homepage;
    Pages.Superapp.IOS.LoginPage login;

    @Test(description="Integration || Login || Validate forget MPIN functionality with valid password and sequence number of series || Android View")
    public void Validate_MPIN_with_valid_credential() {

        ReportManager = new ReportManager(driver);
        loginpage=new LoginPage(driver);
        homepage =new HomePage(driver);
        login=new Pages.Superapp.IOS.LoginPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Validate_forget_MPIN_functionality_with_valid_password",scriptname);
            loginpage.switchToSIT();
            loginpage.switchLanguage();
            loginpage.enterUsername_Android("TestAuto388");
            loginpage.enterPassword_Android("Target@321");
            loginpage.clickActivateMPIN();
            //login.enterOtp();
            loginpage.TypeMPIN("12345");
            loginpage.confirmMPIN("12345");
            loginpage.clickNoBiometric();
            new ReportManager(driver).clickSkip();
            homepage.logout();
            loginpage.forgotMPIN();
            loginpage.valid_recoveryMPIN("Target@321");
            loginpage.newMPIN("32632");
            loginpage.confirm_new_MPIN("32632");
            //homepage.validate_avatar();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Validate_forget_MPIN_functionality_with_valid_passwor", "Validate_forget_MPIN_functionality_with_valid_passwor");
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verif_Login_with_valid_MPIN",
                    "Error on Validate forget MPIN functionality with valid password: /n" + e.getMessage());
            e.printStackTrace();

        }
    }



}