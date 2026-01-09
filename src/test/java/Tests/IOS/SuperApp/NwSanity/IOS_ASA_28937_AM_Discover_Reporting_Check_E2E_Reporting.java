package Tests.IOS.SuperApp.NwSanity;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.ReportingInvestPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_28937_AM_Discover_Reporting_Check_E2E_Reporting extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IOS_ASA_28937_AM_Discover_Reporting_Check_E2E_Reporting")
    public void reportingE2E() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_28937_AM_Discover_Reporting_Check_E2E_Reporting", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnInvestmentFundTab()
                    .clickOnInvestReporting();
            new ReportingInvestPage(driver)
                    .ordersReport()
                    .autoInvestmentReport()
                    .dividendReport()
                    .cashTransReport();
            BaseTest.executionStatus = "Success";
            // Back to home
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_28937_AM_Discover_Reporting_Check_E2E_Reporting",
                    "Error on IOS_ASA_28937_AM_Discover_Reporting_Check_E2E_Reporting: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
