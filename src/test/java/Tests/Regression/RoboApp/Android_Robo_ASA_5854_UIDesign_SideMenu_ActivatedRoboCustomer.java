package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.Home_SDK;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_5854_UIDesign_SideMenu_ActivatedRoboCustomer extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "Verify_UIDesign_SideMenu_RegisteredRoboCustomer")
    public void verify_UIDEsign_SideMenu_ActivatedRoboCustomer() {
        ReportManager = new ReportManager(driver);
        String scriptName = this.getClass().getSimpleName();
        try {
            Report.ReportManager.CreateResultFile("Verify_UIDesign_SideMenu_RegisteredRoboCustomer", scriptName);
            new Footer(driver).clickOnDiscover();
            new Home_SDK(driver).verify_UIDesign_Activated_RoboCustomer_Discover();
            Report.ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Verify_UIDesign_SideMenu_RegisteredRoboCustomer", "Error on Verify_UIDesign_SideMenu_RegisteredRoboCustomer" + e.getMessage());
            e.printStackTrace();
        }

    }
}
