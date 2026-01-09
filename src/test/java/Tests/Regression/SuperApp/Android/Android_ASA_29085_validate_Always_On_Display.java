package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29085_validate_Always_On_Display extends BaseTest {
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
            ReportManager.CreateResultFile("validate_Always_On_Display_user_selection_must_saved",scriptname);
            loginpage.switchToSIT();
            loginpage.switchLanguage();
            loginpage.enterUsername_Android("Autom01");
            loginpage.enterPassword_Android("Abc123");
            loginpage.clickLogin();
            login.enterOtp();
            ReportManager.clickSkip();
            homepage.verify_Always_On_Display();
            homepage.validate_avatar_text();
            homepage.verify_Always_On_Display();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "validate_Always_On_Display_user_selection_must_saved", "validate_Always_On_Display_user_selection_must_saved");
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verif_Login_with_valid_MPIN",
                    "Error on Validate forget MPIN functionality with valid password: /n" + e.getMessage());
            e.printStackTrace();

        }
    }



}