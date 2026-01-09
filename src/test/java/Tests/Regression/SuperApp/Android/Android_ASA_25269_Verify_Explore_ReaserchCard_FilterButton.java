package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.ResearchReportsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25269_Verify_Explore_ReaserchCard_FilterButton extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "Dashboard_Explore_verify_ResearchReportsCard_Available_Dashboard_customize_button ")
    public void verify_Explore_ResearchReport_Filter() {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify_Explore_ResearchReport_Filter", scriptname);
            new HomePage(driver)
                    //.clickOnExploreTab()
                    .clickOnViewMore_ResearchReports()
                    .verify_ResearchCard_Display();
            new ResearchReportsPage(driver)
                    .clickOnFilter()
                    .clickOnSelectSectorDropDownAndSelectSector(1)
                    .clickOnSelectStockDropDownAndSelectStock(1)
                    .selectRecomendedTypeDropDownAndSelectRecomendedType(1)
                    .clickOnClearFilter();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
            writeDatainExcel(" Android_ASA_25264|| select Recommendation Type from Research report filter", "Pass", scriptname);
            writeDatainExcel(" Android_ASA_25262|| select Stock Type from Research report filter", "Pass", scriptname);
            writeDatainExcel(" Android_ASA_25261|| select Sector Type from Research report filter", "Pass", scriptname);
            writeDatainExcel(" Android_ASA_25260|| verify navigate to search filter report", "Pass", scriptname);
            writeDatainExcel(" Android_ASA_25259|| verify Functionality of View More Button Besides Research Report", "Pass", scriptname);
            Thread.sleep(1000);
            writeDatainExcel(" Android_ASA_25258|| verify ResearchCard Details report filter", "Pass", scriptname);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify_Explore_ResearchReport_Filter",
                    "Error on verify_Explore_ResearchReport_Filter: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
