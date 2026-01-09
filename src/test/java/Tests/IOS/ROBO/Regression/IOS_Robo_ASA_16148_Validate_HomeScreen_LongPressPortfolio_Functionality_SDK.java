package Tests.IOS.ROBO.Regression;

import Pages.ROBO.Regression.IOS.GoToMashorah_Portfolio;
import Pages.ROBO.SanityPages.Robo_ASAI_7541_Validate_HomeScreen;
import Pages.ROBO.SanityPages.Robo_ASA_17846_Validate_HomeScreen_LongPressPortfolio_Functionality_SDK_IOS;
import Pages.ROBO.SanityPages.Robo_ASA_17871_Investment_Withdraw_OTP;
import Pages.Superapp.IOS.SuperAppLogin;
import Pages.Superapp.SanityPages.ASA_17101_functionalityOfDiscoverTab;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_16148_Validate_HomeScreen_LongPressPortfolio_Functionality_SDK extends BaseTest {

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

           new ASA_17101_functionalityOfDiscoverTab(driver)
                    .Click_DiscoverTab();
            ReportManager.clickGotit();
            new GoToMashorah_Portfolio(driver)
                    .clickOnGotoMashorah()
                    .verify_DraftPolio()
                    .verify_Archived_Portfolio()
                    .verify_WaitingForFunds_Portfolio()
                    .verify_ActivePortfolio()
                    .verify_Virtual_Portfolio();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Robo_Validate_Homescreen",
                    "Error on Verify_Robo_Validate_Homescreen: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}
