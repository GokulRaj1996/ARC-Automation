package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.ResearchReportsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25267_Verify_Explore_ReaserchCard_FunctionalityOfSearchButton extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "To_verify_ResearchReportsCard_Available_Dashboard_customize_button ")
    public void verify_Explore_ResearchReport_Filter() {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify_Explore_ResearchReport_Filter", scriptname);
            new HomePage(driver)
                    //.clickOnExploreTab()
                    .clickOnViewMore_ResearchReports();
            new ResearchReportsPage(driver)
                    .clickOnFilter()
                    .clickOnSelectSectorDropDownAndSelectSector(1)
                    .clickOnSelectStockDropDownAndSelectStock(1)
                    .selectRecomendedTypeDropDownAndSelectRecomendedType(1)
                    .clickOnSearchButton();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
                   } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify_Explore_ResearchReport_Filter",
                    "Error on verify_Explore_ResearchReport_Filter: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
