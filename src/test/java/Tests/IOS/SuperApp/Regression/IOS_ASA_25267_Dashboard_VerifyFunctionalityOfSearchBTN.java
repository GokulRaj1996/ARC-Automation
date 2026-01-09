package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.ResearchReportsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25267_Dashboard_VerifyFunctionalityOfSearchBTN extends BaseTest {

    @Test(description = "IOS_ASA_25267_Dashboard_VerifyFunctionalityOfSearchBTN")
    public void Dashboard_VerifyFunctionalityOfSearchBTN() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25267_Dashboard_VerifyFunctionalityOfSearchBTN", scriptname);
            new TopBar(driver).selectProductOption("all products");
            new HomePage(driver)
//                    .scrollToResearchReports()
                    .clcikOnViewResearchReports();
            new ResearchReportsPage(driver)
                    .typeSearchKeyword("STC")
                    .ValidateSearchResult("NegativeValidation")
                    .clickOnClearBTN()
                    .typeSearchKeyword("Test")
                    .ValidateNoSearchResultText("No Research report");
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new HomePage(driver).ScrollToTheTop();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25267_Dashboard_VerifyFunctionalityOfSearchBTN",
                    "Error on IOS_ASA_25267_Dashboard_VerifyFunctionalityOfSearchBTN: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
