    package Tests.IOS.SuperApp.NwSanity;

    import Pages.Superapp.IOS.DiscoverPage;
    import Pages.Superapp.IOS.Footer;
    import Pages.Superapp.IOS.TopBar;
    import Report.ReportManager;
    import Tests.BaseTest;
    import org.testng.annotations.Test;

    public class IOS_ASA_17102_Verify_Discover_Screen extends BaseTest {
        ReportManager reportManager;

        @Test(description = "SP 14 || To verify functionality of Discover tab || IOS View",groups = {"regression"})
        public void verifyDiscoverScreen() {
            reportManager = new ReportManager(driver);
            try {
                ReportManager.CreateResultFile("verify_the_functionality_of_DiscoverScreen", this.getClass().getSimpleName());
                new Footer(driver).clickOnDiscover();
                new DiscoverPage(driver).verifyOnSaudiTab();
                new TopBar(driver).clickOnBackBtn();
                new DiscoverPage(driver).verifyOnCrowdTab()
                        .verifyOnInvestTab();
                new TopBar(driver).clickOnBackBtn();
                new DiscoverPage(driver).verifyOnInternationalTab()
                        .verifyOnLmsTab()
                        .verifyOnExtrasTab();
                BaseTest.executionStatus = "Success";
                // BackToHome
                new TopBar(driver).clickOnBackBtn();
                new Footer(driver).clickOnHome();
                ReportManager.TestCaseExecutiveSummary();
            } catch (Exception e) {
                ReportManager.LogResult("micFail", "verify the functionality of Search - IOS View || ASA-17099",
                        "Error on verify the functionality of Search - IOS View || ASA-17099: /n" + e.getMessage());
                e.printStackTrace();
            }

        }
    }
