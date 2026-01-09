package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.ResearchReportsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25259_Dashboard_Research_Report_Download_PDF extends BaseTest {

    @Test(description = "IOS_ASA_25259_Dashboard_Research_Report_Download_PDF")
    public void researchReportDownloadBtn() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25259_Dashboard_Research_Report_Download_PDF", scriptname);
            new HomePage(driver)
//                    .scrollToResearchReports()
                    .clcikOnViewResearchReports();
            new ResearchReportsPage(driver)
                    .clickOnViewPdfBtn(0);
            new TopBar(driver).clickOnDownloadBtn()
                    .clickOnNativeCloseBtn();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn()
                    .clickOnBackBtn();
            new HomePage(driver).ScrollToTheTop();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25259_Dashboard_Research_Report_Download_PDF",
                    "Error on IOS_ASA_25259_Dashboard_Research_Report_Download_PDF: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
