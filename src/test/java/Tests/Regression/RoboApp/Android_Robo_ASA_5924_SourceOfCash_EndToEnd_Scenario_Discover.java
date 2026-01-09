package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.InvestMyGoal;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_5924_SourceOfCash_EndToEnd_Scenario_Discover extends BaseTest {
    @Test(description = "ASA-5924|| Choose Source of Cash] - End to End Scenario\" Discover - End to End Scenario (Through Side Menu)")
    public void verify_SourceOfCash_E2E_Scenario() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify_SourceOfCash_E2E_Scenario", scriptname);
           new Footer(driver).clickOnDiscover();
            new InvestMyGoal(driver)
                    .click_InvestMyGoal()
                    .VerifyAccountDetails_Discover();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Source of Cash - End to End Scenario Discover - End to End Scenario", e.getMessage());
            e.printStackTrace();
        }
    }
}
