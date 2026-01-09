package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.Home_SDK;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_6522_CheckUIDesign_CashManagement extends BaseTest {
    @Test(description = " UI Design Cash Management-Verify Not Display the AIRajhiMashorah")
    public void verify_UIDesign_CashManagement() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("UI_Design_CashManagement_NotDisplay_AIRajhiMashorah", scriptname);
            new Home_SDK(driver).verify_CashManagement_AIRajhiBankAccount();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "UI_Design_CashManagement_NotDisplay_AIRajhiMashorah", e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
