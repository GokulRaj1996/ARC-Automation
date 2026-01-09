    package Tests.IOS.SuperApp.NwSanity;

    import Pages.Superapp.IOS.Footer;
    import Pages.Superapp.IOS.Profile_SettingsPage;
    import Pages.Superapp.IOS.SearchPage;
    import Pages.Superapp.IOS.TopBar;
    import Report.ReportManager;
    import Tests.BaseTest;
    import org.testng.annotations.Test;

    public class IOS_ASA_17099_Verify_DashBoard_Search extends BaseTest {

        @Test(description = "General search || To verify the functionality of Search - IOS View",groups = {"regression"})
        public void verifyDashboardSearch() {
            String scriptName = this.getClass().getSimpleName();
            try {
                ReportManager.CreateResultFile("verify_the_functionality_of_Search_IOS_ASA_17099", scriptName);
                new TopBar(driver).clickOnSearchBtnIOS();
                new SearchPage(driver).searchAndClickOnSuggestionIOS("settings");
                ReportManager.clickGotit();
                new Profile_SettingsPage(driver)
                        .verifyOnPersonalInfo();
                new TopBar(driver).clickOnBackBtn()
                        .clickOnBackBtn()
                        .clickOnBackBtn();
                new Footer(driver).clickOnHome();
                BaseTest.executionStatus = "Success";
                ReportManager.TestCaseExecutiveSummary();
            } catch (Exception e) {
                ReportManager.LogResult("micFail", "verify the functionality of Search - IOS View || ASA-17099",
                        "Error on verify the functionality of Search - IOS View || ASA-17099: /n" + e.getMessage());
                e.printStackTrace();
            }

        }
    }
