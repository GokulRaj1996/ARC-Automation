package Tests.Android.NewSanity;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.SettingsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_17521_Edit_Personal_Information extends BaseTest{

    ReportManager ReportManager;
    HomePage homepage;

    SettingsPage settingsPage;

    @Test(description = "Settings || Edit Personal Information || Android View")
    public void verifyEditPersonalInfo() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager = new ReportManager(driver);
            settingsPage =new SettingsPage(driver);
            //Thread.sleep(5000);
            ReportManager.CreateResultFile("Edit_Personal_Information", scriptname);
            settingsPage.clickOnProfileBtn();
           // settingsPage.clickOnGotItBtn();
            ReportManager.clickSkip();
            settingsPage.clickOnPersonalInformation();
           // settingsPage.clickOnEditBtn();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
           // writeDatainExcel("","","");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }




}
