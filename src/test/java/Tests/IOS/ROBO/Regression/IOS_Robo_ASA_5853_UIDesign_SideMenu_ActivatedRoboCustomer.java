package Tests.IOS.ROBO.Regression;

import Pages.ROBO.Regression.IOS.Home_SDK;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_5853_UIDesign_SideMenu_ActivatedRoboCustomer extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "Verify_UIDesign_SideMenu_RegisteredRoboCustomer")
    public void verify_UIDEsign_SideMenu_ActivatedRoboCustomer() {
        ReportManager = new ReportManager(driver);
        String scriptName = this.getClass().getSimpleName();
        try {
            Report.ReportManager.CreateResultFile("Verify_UIDesign_SideMenu_RegisteredRoboCustomer", scriptName);
            new Footer(driver).clickOnDiscover();
            ReportManager.clickGotit();
//            new Home_SDK(driver)
//                    .scrollToGotoMashorah()
//                    .verify_UIDesign_Activated_RoboCustomer_Discover();
            BaseTest.executionStatus="Success";
            Report.ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Verify_UIDesign_SideMenu_RegisteredRoboCustomer", "Error on Verify_UIDesign_SideMenu_RegisteredRoboCustomer" + e.getMessage());
            e.printStackTrace();
        }

    }
}
