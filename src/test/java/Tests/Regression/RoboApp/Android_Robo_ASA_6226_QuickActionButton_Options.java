package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.Home_SDK;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_6226_QuickActionButton_Options extends BaseTest {
    @Test(description = " To Verify Quick Action Button Options")
    public void verify_QuickActionButton_Options() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_QuickActionButton_Options", scriptname);
            new Home_SDK(driver).clickQuickAction();
           //TODO: Need to Verify The Quick Button Options , As of Now We cant Find the Locators for that
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_QuickActionButton_options", e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
