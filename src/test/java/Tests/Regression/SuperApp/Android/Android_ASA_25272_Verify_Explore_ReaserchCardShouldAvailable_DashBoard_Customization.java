package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25272_Verify_Explore_ReaserchCardShouldAvailable_DashBoard_Customization extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "Dashboard || Explore || To verify ResearchReportsCard Available in Dashboard of customize button ")
    public void verifyResearchReportsCardAvailableDashboardCustomize() {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify_ResearchReports_CardAvailableDashboard", scriptname);
            new HomePage(driver)
                    //.clickOnExploreTab()
                   // .verify_ResearchReports_Customize();
                    . clickOnViewMore_ResearchReports();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verifyResearchReportsCardAvailableDashboardCustomize",
                    "Error on verifyResearchReportsCardAvailableDashboardCustomize: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
