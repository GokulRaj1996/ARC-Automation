package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.ResearchReportsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25261_Dashboard_VerifySectorResearchReportFilter extends BaseTest {

    @Test(description = "IOS_ASA_25261_Dashboard_VerifySectorResearchReportFilter")
    public void Dashboard_VerifySectorResearchReportFilter() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25261_Dashboard_VerifySectorResearchReportFilter", scriptname);
            new HomePage(driver)
//                    .scrollToResearchReports()
                    .clcikOnViewResearchReports();
            new ResearchReportsPage(driver)
                    .clickOnFilterIcon()
                    .clickOnSectorDM()
                    .validateSectorDMOptions();
//                    .clickOnSearch();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn().clickOnBackBtn();
            new HomePage(driver).ScrollToTheTop();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25261_Dashboard_VerifySectorResearchReportFilter",
                    "Error on IOS_ASA_25261_Dashboard_VerifySectorResearchReportFilter: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
