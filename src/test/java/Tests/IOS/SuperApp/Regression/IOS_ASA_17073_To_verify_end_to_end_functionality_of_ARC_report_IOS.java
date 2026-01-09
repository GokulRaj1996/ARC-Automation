package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17073_To_verify_end_to_end_functionality_of_ARC_report_IOS extends BaseTest{
    @Test(description = "SP 25 ||Dashboard || Report || To verify end to end functionality of ARC report - IOS View")
    public void VerifyARCreport() throws InterruptedException {
        try {
            ReportManager.CreateResultFile("VerifyARCreport", this.getClass().getSimpleName());
            new TopBar(driver).selectProductOption("all products");
            new HomePage(driver)
                    .scrollToResearchReports().clcikOnViewResearchReports();
            new AlertPage(driver).clickOnReachedBtn();
            new HomePage(driver).ValidateResearchCardExistInDashboard();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", " verifyShariahList",
                    "Error on verifyShariahList: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
