package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.ResearchReportsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25272_Dashboard_VerifyResearchCardAvailableForDashboard extends BaseTest {

    @Test(description = "IOS_ASA_25272_Dashboard_VerifyResearchCardAvailableForDashboard")
    public void Dashboard_VerifyResearchCardAvailableForDashboar() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25259_Dashboard_VerifyViewMoreBTNResearchReportFilter", scriptname);
            new TopBar(driver).selectProductOption("all products");
            new HomePage(driver)
                    .ValidateResearchCardExistInDashboard();
            BaseTest.executionStatus = "Success";
//            new HomePage(driver).ScrollToTheTop();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25272_Dashboard_VerifyResearchCardAvailableForDashboard",
                    "Error on IOS_ASA_25272_Dashboard_VerifyResearchCardAvailableForDashboard: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
