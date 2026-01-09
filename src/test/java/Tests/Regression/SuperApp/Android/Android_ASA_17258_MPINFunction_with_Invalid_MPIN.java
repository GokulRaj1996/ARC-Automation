package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.LoginPage;
import Pages.Superapp.Android.HomePage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17258_MPINFunction_with_Invalid_MPIN extends BaseTest {
    ReportManager ReportManager;
    LoginPage loginpage;
    HomePage homepage;

    @Test(description="Integration || Login || To validate forget MPIN functionality with invalid password || Android View")
    public void Validate_MPIN_with_valid_credential() {

        ReportManager = new ReportManager(driver);
        loginpage=new LoginPage(driver);
        homepage =new HomePage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("MPINFunction_with_Invalid_MPIN",scriptname);
            loginpage.switchToSIT();
            loginpage.switchLanguage();
            loginpage.enterUsername_Android("TestAuto472");
            loginpage.enterPassword_Android("Target@321");
            loginpage.clickActivateMPIN();
            loginpage.TypeMPIN("12345");
            loginpage.confirmMPIN("12345");
            loginpage.clickNoBiometric();
            ReportManager.clickSkip();
            homepage.logout();
            loginpage.Invalid_MPIN("12345");
            loginpage.Invalid_MPIN_Error();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "MPINFunction_with_Invalid_MPIN", "MPINFunction_with_Invalid_MPIN");
           // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "validate forget MPIN functionality with invalid password || Android View",
                    "Error on forget MPIN functionality with invalid password: /n" + e.getMessage());
            e.printStackTrace();

        }
    }



}

