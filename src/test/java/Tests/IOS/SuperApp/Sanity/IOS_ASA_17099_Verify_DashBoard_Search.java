package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.SearchPage;
import Pages.Superapp.IOS.Profile_SettingsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17099_Verify_DashBoard_Search extends BaseTest {
    ReportManager reportManager;

    @Test(description = "SP-13 || Dashboard || General search || To verify the functionality of Search - IOS View || ASA-17099")
    public void verifyDashboardSearch() {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("verify_the_functionality_of_Search_IOS_ASA_17099", this.getClass().getSimpleName());
            new TopBar(driver).clickOnSearchBtnIOS();
            new SearchPage(driver).searchAndClickOnSuggestionIOS("settings");
            reportManager.clickGotit();
            new Profile_SettingsPage(driver)
                    .verifyOnPersonalInfo();
            new TopBar(driver).clickOnBackBtn()
                    .clickOnBackBtn()
                    .clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "verify the functionality of Search - IOS View || ASA-17099",
                    "Error on verify the functionality of Search - IOS View || ASA-17099: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
