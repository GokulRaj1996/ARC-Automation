package Tests.Regression.RoboApp;


import Pages.ROBO.Regression.Android.Home_SDK;
import Pages.Superapp.Android.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_7538_Validate_Intro_screens_functionality extends BaseTest {
    LoginPage loginpage;
    Home_SDK homepage;
    @Test(description = "[Robo][SDK] - Validate the \"Intro screens\" functionality- Android")
    public void Verify_Confirm_Investment_Details() {
        String scriptname = this.getClass().getSimpleName();
        loginpage=new LoginPage(driver);
        homepage=new Home_SDK(driver);
        try {
            ReportManager.CreateResultFile("[Robo][SDK]_Validate_Intro screens_functionality_Android", scriptname);
            loginpage.switchToSIT();
            loginpage.switchLanguage();
            loginpage.enterUsername_Android("Testauto529") ;
            loginpage.enterPassword_Android("Target@123");
            loginpage.clickLogin();
            homepage.clickExploreNow();

            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify The Robo Advisory- Confirm Investment Details:/n", e.getMessage());
        e.printStackTrace();
        }
    }
}
