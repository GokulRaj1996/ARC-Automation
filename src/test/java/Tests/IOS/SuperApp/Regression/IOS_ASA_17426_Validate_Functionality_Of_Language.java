package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17426_Validate_Functionality_Of_Language extends BaseTest {

    @Test(description = "Settings || General || To validate the functionality of language || IOS View|| ASA_17426")
    public void Validate_Functionality_Of_Language() throws Exception {
        try {
            ReportManager.CreateResultFile("Validate_Functionality_Of_Language", this.getClass().getSimpleName());
            new TopBar(driver).clickOnProfileIcon();
            new Profile_SettingsPage(driver).clickOnLanguage().selectArabicLang().saveSelectedLang();
            new TopBar(driver).clickOnProfileIcon();
            new Profile_SettingsPage(driver).clickOnLanguage().selectEnglishLang().saveSelectedLang();
            new HomePage(driver).validateOnHomeScrExist();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Validate_Functionality_Of_Language",
                    "Error : Validate_Functionality_Of_Language: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}