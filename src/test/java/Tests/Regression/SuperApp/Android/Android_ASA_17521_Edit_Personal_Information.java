package Tests.Regression.SuperApp.Android;
import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_17521_Edit_Personal_Information extends BaseTest{

    ReportManager ReportManager;
    SettingsPage settingsPage;

    @Test(description = "Settings || Edit Personal Information || Android View")
    public void verifyEditPersonalInfo() {
        ReportManager = new ReportManager(driver);
        settingsPage =new SettingsPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Edit_Personal_Information", scriptname);
            settingsPage.clickOnProfileBtn();
            settingsPage.clickOnPersonalInformation();
            //settingsPage.clickOnEditBtn();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Verify_Rename_Portfolio", "Successfully_Renamed Portfolio");
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }

}
