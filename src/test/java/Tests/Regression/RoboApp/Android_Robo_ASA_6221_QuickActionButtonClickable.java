package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.Home_SDK;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_6221_QuickActionButtonClickable extends BaseTest {
    @Test(description = " To Verify Quick Action Button is Clickable")
    public void verify_QuickActionButton_Clickable() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_QuickActionButton_Clickable", scriptname);
            new Home_SDK(driver).clickQuickAction();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_QuickActionButton_Clickable", e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
