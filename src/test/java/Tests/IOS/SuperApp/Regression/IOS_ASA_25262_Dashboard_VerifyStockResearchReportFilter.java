package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25262_Dashboard_VerifyStockResearchReportFilter extends BaseTest {

    @Test(description = "IOS_ASA_25262_Dashboard_VerifyStockResearchReportFilter")
    public void Dashboard_VerifyStockResearchReportFilter() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25262_Dashboard_VerifyStockResearchReportFilter", scriptname);
            new HomePage(driver)
//                    .scrollToResearchReports()
                    .clcikOnViewResearchReports();
            new ResearchReportsPage(driver)
                    .clickOnFilterIcon()
                    .selectStock()
                    .validateSectorDefaultValue();
//                    .clickOnSearch();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn().clickOnBackBtn();
            new HomePage(driver).ScrollToTheTop();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25262_Dashboard_VerifyStockResearchReportFilter",
                    "Error on IOS_ASA_25262_Dashboard_VerifyStockResearchReportFilter: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
