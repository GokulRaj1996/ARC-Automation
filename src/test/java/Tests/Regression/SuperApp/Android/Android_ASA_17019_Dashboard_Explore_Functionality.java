package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17019_Dashboard_Explore_Functionality extends BaseTest {
    ReportManager ReportManager;
    //HomePage homepage;
    TradePadSaudiPage tradePadSaudiPage;
    @Test(description = "Dashboard || Explore ||To verify functionality of News & Updates  - Android view || ASA-17019")
    public void verifyOnNewsSection() {
        try {
            String scriptname = this.getClass().getSimpleName();
            ReportManager.CreateResultFile("Regression_ASA_17222_GenerateReport_OnlineStatement", scriptname);
            new HomePage(driver)
                    //.clickOnExploreTab()
                    .verifyOnNewsViewMoreBtn();
            BaseTest.executionStatus="Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (
                Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
