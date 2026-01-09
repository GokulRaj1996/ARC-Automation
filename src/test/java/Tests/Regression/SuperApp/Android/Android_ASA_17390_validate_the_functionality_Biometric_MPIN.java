package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.LoginPage;
import Pages.Superapp.Android.SaudiMarketOrders;
import Pages.Superapp.Android.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17390_validate_the_functionality_Biometric_MPIN extends BaseTest {

    SuperAppLogin superapplogin;
    LoginPage loginpage;
    ReportManager ReportManager;
    HomePage homePage;
@Test(description="Settings || To validate the functionality of Biometric and MPIN || Android View")
    public void Validate_BioMetric_with_invalid_credential() {

        ReportManager = new ReportManager(driver);
        loginpage = new LoginPage(driver);
        homePage = new HomePage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Functionality_of_BioMetric_and_MPIN", scriptname);
            homePage.validate_avatar_profile();
            homePage.click_avatar_profile();
            //ReportManager.clickGotit();
            ReportManager.LogResult("micPass", "Click on Settings Link", "Settings Link Clicked Sucessfully");
            homePage.clickOnFaceID();
            homePage.enablebiometric();
            homePage.enableMPIN();
            loginpage.TypeMPIN("12345");
            loginpage.confirmsetUpMPIN("12345");
            homePage.validate_Mpin_message();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Verify_Functionality_of_BioMetric_and_MPIN", "Verify_Functionality_of_BioMetric_and_MPIN");
            //ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Functionality of BioMetric_and_MPIN",
                    "Error on Functionality of BioMetric_and_MPIN: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
