package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.ResearchReportsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25269_Dashboard_VerifyFunctionalityOfClearFillterBTN extends BaseTest {

    @Test(description = "IOS_ASA_25269_Dashboard_VerifyFunctionalityOfClearFillterBTN")
    public void Dashboard_VerifyFunctionalityOfClearFillterBTN() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25269_Dashboard_VerifyFunctionalityOfClearFillterBTN", scriptname);
            new TopBar(driver).selectProductOption("all products");
            new HomePage(driver)
                    .clcikOnViewResearchReports();
            new ResearchReportsPage(driver)
                    .clickOnFilterIcon()
                    .clickOnClearFilterBtn();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn().clickOnBackBtn();
//            new HomePage(driver).ScrollToTheTop();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25269_Dashboard_VerifyFunctionalityOfClearFillterBTN",
                    "Error on IOS_ASA_25269_Dashboard_VerifyFunctionalityOfClearFillterBTN: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
