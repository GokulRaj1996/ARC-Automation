package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.Home_SDK;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_6254_AddMashorahE2E extends BaseTest {
    @Test(description = "Add Mashorah to ARC Quick Action[E2E Scenario] ")
    public void verify_AddMashorahE2E_Scenario() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_AddMashorahToARCQuickAction_E2EScenario", scriptname);
            new Home_SDK(driver).clickQuickAction()
                    .click_AIRajhiMashorah()
                    .verify_RoboSDKPage();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_AddMashorahToARCQuickAction_E2EScenario", e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
