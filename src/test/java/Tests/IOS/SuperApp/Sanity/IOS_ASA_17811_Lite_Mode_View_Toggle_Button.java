package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.Profile_SettingsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17811_Lite_Mode_View_Toggle_Button extends BaseTest {
    ReportManager reportManager;
    @Test(description = "IOS_ASA_17811_Lite_Mode_View_Toggle_Button")
    public void verifyLiteModeToggle() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("IOS_ASA_17811_Lite_Mode_View_Toggle_Button", scriptname);
            ///////////
//            new TopBar(driver).clickOnProfileIconIOS();
            new TopBar(driver).clickOnProfileIcon();
            new Profile_SettingsPage(driver).clickOnLiteModeToggle();
            new TopBar(driver).clickOnProfileIcon();
            new Profile_SettingsPage(driver).clickOnLiteModeToggle();
//            new PopUps(driver).clickOnExploreSkipBTN();
//            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "IOS_ASA_17811_Lite_Mode_View_Toggle_Button",
                    "Error on IOS_ASA_17811_Lite_Mode_View_Toggle_Button: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
