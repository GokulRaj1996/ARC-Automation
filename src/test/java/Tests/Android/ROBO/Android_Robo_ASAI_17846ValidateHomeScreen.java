package Tests.Android.ROBO;

import Pages.Superapp.SanityPages.ASA_17101_functionalityOfDiscoverTab;
import Pages.ROBO.SanityPages.Robo_ASAI_7541_Validate_HomeScreen;
import Pages.ROBO.SanityPages.Robo_ASA_17871_Investment_Withdraw_OTP;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASAI_17846ValidateHomeScreen extends BaseTest {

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
            ReportManager.CreateResultFile("Verify_Robo_Validate_Homescreen1",scriptname);

            new ASA_17101_functionalityOfDiscoverTab(driver)
                    .Click_DiscoverTab();
            new Robo_ASA_17871_Investment_Withdraw_OTP(driver)
                    .click_GotoMashorah();
            new Robo_ASA_17871_Investment_Withdraw_OTP(driver)
                    .selectActivePortfolio()
                    .clickDollarSymbol()
                    .verify_Investment_Withdraw_Options();
            Report.ReportManager.navigatetoHome();

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Robo_Validate_Homescreen1",
                    "Error on Verify_Robo_Validate_Homescreen: /n" + e.getMessage());
            e.printStackTrace();

        }
    }



}
