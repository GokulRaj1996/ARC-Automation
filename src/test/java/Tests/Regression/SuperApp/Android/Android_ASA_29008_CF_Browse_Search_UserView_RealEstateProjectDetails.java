package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.CrowdFundsPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29008_CF_Browse_Search_UserView_RealEstateProjectDetails extends BaseTest {
   CrowdFundsPage crowdFundPage;

    @Test
    public void verifyBrowseSearchAvailabilityInvestRealEstateProject() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_regression_ASA29006_verifyBrowseSearchAvailabilityInvestRealEstateProject", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver).clickOnTradeBtn("Crowd");
            crowdFundPage = new CrowdFundsPage(driver);
            crowdFundPage.verifySearchCrowdFundPage("Crowd");
            new MarketsPage(driver)
                    .clickOnCFProjects();
            crowdFundPage.verifyOrderDetails();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on Android_regression_ASA29006_verifyBrowseSearchAvailabilityInvestRealEstateProject", e.getMessage());
        }
    }
}
