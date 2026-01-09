package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.SanityPages.ASA_17595_SuperApp_LiteMode;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25624_Verify_Dashboard extends BaseTest {
    ReportManager ReportManager;
    //HomePage homepage;
    @Test(description = "SuperApp_LiteMode_Verify_Dashboard")
    public void Verify_Dashboard() {
        String scriptname = this.getClass().getSimpleName();
        ReportManager=new ReportManager(driver);
       // homepage=new HomePage(driver);
        try {
            ReportManager.CreateResultFile("SuperApp_LiteMode_Verify_Dashboard", scriptname);
            new ASA_17595_SuperApp_LiteMode(driver)
                    .click_ProfileIcon();
            ReportManager.clickGotit();
            new ASA_17595_SuperApp_LiteMode(driver)
                    .verifyLiteModeDisabled();
            new HomePage(driver).verifyDashboard();
            new ASA_17595_SuperApp_LiteMode(driver)
                    .click_ProfileIcon();
            ReportManager.clickGotit();
            new ASA_17595_SuperApp_LiteMode(driver)
                    .verifyLiteModeDisabled();
            BaseTest.executionStatus="Success";
            //ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "SuperApp Lite: Enable or Disable from Setting_To verify user is able to view Enable or Disable toggle button",
                    "Error on SuperApp Lite: Enable or Disable from Setting_To verify user is able to view Enable or Disable toggle button: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
