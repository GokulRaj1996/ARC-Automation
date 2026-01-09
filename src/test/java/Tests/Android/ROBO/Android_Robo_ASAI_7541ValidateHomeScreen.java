package Tests.Android.ROBO;

import Pages.ROBO.Regression.Android.GoToMashorah_Portfolio;
import Pages.ROBO.Regression.Android.Home_SDK;
import Pages.ROBO.SanityPages.Robo_ASAI_7541_Validate_HomeScreen;
import Pages.ROBO.SanityPages.Robo_ASA_17871_Investment_Withdraw_OTP;
import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.SanityPages.ASA_17101_functionalityOfDiscoverTab;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;


public class Android_Robo_ASAI_7541ValidateHomeScreen extends BaseTest {

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    Robo_ASAI_7541_Validate_HomeScreen verifyValidateHomeScreen;

    @Test(priority = 1)
    public void verifyValidateHomeScreen() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyValidateHomeScreen = new Robo_ASAI_7541_Validate_HomeScreen(driver);


        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Robo_Validate_Homescreen", scriptname);

            new Footer(driver)
                    .clickOnDiscover();
           // new DiscoverPage(driver).clickOnProduct("Robo");
            new GoToMashorah_Portfolio(driver).clickGotoMashorah()

                    //  .verify_DraftPolio()
                    .verify_Archived_Portfolio()
                    .verify_WaitingForFunds_Portfolio()
                    //   .verify_ActivePortfolio()
                    .verify_Virtual_Portfolio();
          //  Report.ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Robo_Validate_Homescreen",
                    "Error on Verify_Robo_Validate_Homescreen: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}
