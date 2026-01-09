package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17251_Validate_BioMetric_with_invalid_credential extends BaseTest {


    Report.ReportManager ReportManager;
    LoginPage loginpage;

    @Test(description="Integration | Login | validate Biometric login activation functionality with invalid user name/NIN & invalid Password")
    public void Validate_BioMetric_with_invalid_credential() {
        ReportManager = new ReportManager(driver);
        loginpage=new LoginPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_BioMetric_withoutMPIN",scriptname);
            loginpage.switchToSIT();
            loginpage.switchLanguage();
            loginpage.enterUsername_Android("TestTest1") ;
            loginpage.enterPassword_Android("Test@123");
            loginpage.clickLogin();
            loginpage.validate_invalid_cred();
            loginpage.clickActivateBiometrics();
            loginpage.pass_biometric();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Verify_BioMetric_withoutMPIN", "Verify_BioMetric_withoutMPIN is working successfully");
            //ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_BioMetric_Login_withoutMPIN",
                    "Error on Verify_BioMetric_Login_withoutMPIN: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
