package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.ResearchReportsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25260_Dashboard_VerifyNavigationToResearchReportFilter extends BaseTest {

    @Test(description = "IOS_ASA_25260_Dashboard_VerifyNavigationToResearchReportFilter")
    public void Dashboard_VerifyNavigationToResearchReportFilter() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25260_Dashboard_VerifyNavigationToResearchReportFilter", scriptname);
            new HomePage(driver)
//                    .scrollToResearchReports()
                    .clcikOnViewResearchReports();
            new ResearchReportsPage(driver)
                    .validateSearchAndFilterIcon();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new HomePage(driver).ScrollToTheTop();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25260_Dashboard_VerifyNavigationToResearchReportFilter",
                    "Error on IOS_ASA_25260_Dashboard_VerifyNavigationToResearchReportFilter: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
