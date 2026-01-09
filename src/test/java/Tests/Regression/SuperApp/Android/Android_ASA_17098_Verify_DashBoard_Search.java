package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.SearchPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17098_Verify_DashBoard_Search extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "SP-14 || Dashboard ||General search || To verify the functionality of Search - Android View || ASA-17098")
    public void verifyDashboardSearch() {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_17098_Verify_DashBoard_Search", scriptname);
            new TopBar(driver).clickOnSearchBtn();
            new SearchPage(driver).searchAndClickOnSuggestion("settings")
                    .clickOnCancelBtn();

            // .searchAndClickOnSuggestion("settings")
            //.clickOnCrossIcon();
            // ReportManager.navigatetoHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_DashBoard_Search",
                    "Error on Verify_DashBoard_Search\": /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
