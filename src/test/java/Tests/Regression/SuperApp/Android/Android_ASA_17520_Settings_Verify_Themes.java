package Tests.Regression.SuperApp.Android;
import Pages.Superapp.Android.*;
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
            ReportManager.CreateResultFile("Android_ASA_17520_To_validate_functionality_of_verify_themes", scriptname);
            settingsPage.clickOnProfileBtn();
          //  settingsPage.clickOnGotItBtn();
            ReportManager.clickSkip();
            settingsPage.clickOnThemeBtn();
            settingsPage.clickOnDarkTheme();
             settingsPage.clickOnApplyBtn();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "To_validate_functionality_of_verify_themes", "To_validate_functionality_of_Session_Time_Out");
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To_validate_functionality_of_verify_themes", "Error on validate_functionality_of_verify_themes /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
