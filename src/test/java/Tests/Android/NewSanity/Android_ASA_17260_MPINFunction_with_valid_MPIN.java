package Tests.Android.NewSanity;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17260_MPINFunction_with_valid_MPIN extends BaseTest {
    Report.ReportManager ReportManager;
    LoginPage loginpage;
    HomePage homepage;

    @Test(description = "Integration || Login || Validate forget MPIN functionality with valid password || Android View ")
    public void Validate_MPIN_with_valid_credential() {

        ReportManager = new ReportManager(driver);
        loginpage = new LoginPage(driver);
        homepage = new HomePage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("MPINFunction_with_Invalid_MPIN", scriptname);
            loginpage.switchToSIT();
            loginpage.switchLanguage();
            loginpage.enterUsername_Android("TestAuto472");
            loginpage.enterPassword_Android("Target@123");
            loginpage.clickActivateMPIN();
            loginpage.TypeMPIN("12345");
            loginpage.confirmMPIN("12345");
            new Pages.Superapp.IOS.LoginPage(driver).enterOtp();
            homepage.clickSkip();
            homepage.logout();
            loginpage.Invalid_MPIN("12345");
            loginpage.Invalid_MPIN_Error();
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "MPINFunction_with_Invalid_MPIN", "MPINFunction_with_Invalid_MPIN");

            ReportManager.TestCaseExecutiveSummary();

            ReportManager.CreateResultFile("MPINFunction_with_valid_MPIN", scriptname);

            loginpage.switchToSIT();

            loginpage.switchLanguage();

            loginpage.enterUsername_Android("TestAuto472");

            loginpage.enterPassword_Android("Target@123");

            loginpage.clickActivateMPIN();

            loginpage.TypeMPIN("12345");

            loginpage.confirmMPIN("12345");

            new Pages.Superapp.IOS.LoginPage(driver).enterOtp();

            homepage.clickSkip();

            homepage.logout();

            loginpage.MPIN("12345");

            homepage.validate_avatar();

            BaseTest.executionStatus = "Success";

            ReportManager.LogResult("micPass", "MPINFunction_with_valid_MPIN", "MPINFunction_with_valid_MPIN");

            //Report.ReportManager.navigatetoHome();

            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verif_Login_with_valid_MPIN",
                    "Error on Verify_Login_with_valid_MPIN: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}
