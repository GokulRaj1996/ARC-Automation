package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.ReportingsPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_15886_AM_Reports_VerifyReportAccess extends BaseTest {

    ReportManager ReportManager;

    @Test
    public void verify_Am_ReportAccess() {
        ReportManager = new ReportManager(driver);
        String scriptName = this.getClass().getSimpleName();
        try {

            ReportManager.CreateResultFile("Verify_AM_ReportAccess", scriptName);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).xyCoordinates().clickOnReports_InvestmendFund();
            new ReportingsPage(driver).clickOnOrdersReport();
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on Verify_AM_ReportAccess", e.getMessage());
            e.printStackTrace();
        }
    }
}
