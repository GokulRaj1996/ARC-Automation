package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_17595_SuperApp_LiteMode;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17595_SuperApp_LiteMode extends BaseTest {
	ReportManager ReportManager;
    @Test(description = "ASA-17595|SuperApp Lite: Enable or Disable from Setting || verify user is able to view Enable or Disable toggle button for SuperApp Lite mode-Android /IOS")
    public void verify_Functionality_ActiveAlerts() {
        String scriptname = this.getClass().getSimpleName();
        ReportManager=new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("SuperApp_LiteMode", scriptname);
            new ASA_17595_SuperApp_LiteMode(driver)
                    .click_ProfileIcon();
            ReportManager.clickGotit();
            new ASA_17595_SuperApp_LiteMode(driver)
                    .verifyLiteModeDisabled();
            Thread.sleep(5000);
            new ASA_17595_SuperApp_LiteMode(driver)
                    .click_ProfileIcon();
            ReportManager.clickGotit();
            new ASA_17595_SuperApp_LiteMode(driver)
                    .verifyLiteModeDisabled();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "SuperApp Lite: Enable or Disable from Setting_To verify user is able to view Enable or Disable toggle button",
                    "Error on SuperApp Lite: Enable or Disable from Setting_To verify user is able to view Enable or Disable toggle button: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
