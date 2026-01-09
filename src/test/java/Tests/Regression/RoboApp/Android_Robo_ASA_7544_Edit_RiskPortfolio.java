package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.GoToMashorah_Portfolio;
import Pages.ROBO.SanityPages.Robo_ASAI_7541_Validate_HomeScreen;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;


public class Android_Robo_ASA_7544_Edit_RiskPortfolio extends BaseTest {

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    Robo_ASAI_7541_Validate_HomeScreen verifyValidateHomeScreen;

    @Test(priority = 1)
    public void verify_Edit_RiskPortfolio() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify_Edit_RiskPortfolio", scriptname);

            new Footer(driver)
                    .clickOnDiscover();
            new GoToMashorah_Portfolio(driver)
                    .clickOnGotoMashorah();
            new GoToMashorah_Portfolio(driver)
                    .click_DraftPortfolio()
                    .click_EditPortfolio();
            Report.ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify_Edit_RiskPortfolio",
                    "Error on verify_Edit_RiskPortfolio: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}
