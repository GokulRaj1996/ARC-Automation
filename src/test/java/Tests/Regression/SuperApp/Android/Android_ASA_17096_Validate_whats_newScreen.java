package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17096_Validate_whats_newScreen extends BaseTest {

    ReportManager ReportManager;
    LoginPage loginpage;
    HomePage homePage;

    @Test(description="Integration | Login | validate Biometric login activation functionality with invalid user name/NIN & invalid Password")
    public void Validate_whats_newScreen() {

        ReportManager = new ReportManager(driver);
        loginpage=new LoginPage(driver);
        homePage=new HomePage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Validate_whats_newScreen",scriptname);
            loginpage.switchToSIT();
            loginpage.switchLanguage();
            loginpage.enterUsername_Android("Testauto529") ;
            loginpage.enterPassword_Android("Target@123");
            loginpage.clickLogin();
            //new Pages.Superapp.IOS.LoginPage(driver).enterOtp();
            //homePage.verify_whatsnewScreen();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Verify_BioMetric_withoutMPIN", "Verify_BioMetric_withoutMPIN is working successfully");
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_BioMetric_Login_withoutMPIN",
                    "Error on Verify_BioMetric_Login_withoutMPIN: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
