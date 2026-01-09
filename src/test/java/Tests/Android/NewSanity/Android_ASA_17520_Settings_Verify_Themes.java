package Tests.Android.NewSanity;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.SettingsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17520_Settings_Verify_Themes extends BaseTest {


    ReportManager ReportManager;
    HomePage homepage;

    SettingsPage settingsPage;
    String scriptname = this.getClass().getSimpleName();
    @Test(description = "Settings || Verify usability of different themes || Android")
    public void verifyThemese() {
        try {

            ReportManager = new ReportManager(driver);
            settingsPage =new SettingsPage(driver);
          //  Thread.sleep(5000);
            ReportManager.CreateResultFile("To_validate_functionality_of_Session_Time_Out", scriptname);
            settingsPage.clickOnProfileBtn();
          //  settingsPage.clickOnGotItBtn();
            ReportManager.clickSkip();
            settingsPage.clickOnThemeBtn();
             settingsPage.clickOnApplyBtn();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
