package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.Home_SDK;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_6249_FunctionalityOfQuickNavigation extends BaseTest {
    @Test(description = " Functionality of QuickNavigation")
    public void verify_Validate_Functionality_QuickNavigation() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Functionality_QuickNavigation", scriptname);
            new Home_SDK(driver).clickQuickAction().click_AIRajhiMashorah();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on Verify_Functionality_QuickNavigation", e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
