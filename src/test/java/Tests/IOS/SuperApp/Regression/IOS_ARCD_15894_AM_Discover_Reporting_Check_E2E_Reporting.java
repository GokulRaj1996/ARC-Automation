package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ARCD_15894_AM_Discover_Reporting_Check_E2E_Reporting extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IOS_ARCD_15894_AM_Discover_Reporting_Check_E2E_Reporting")
    public void reportingE2E() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ARCD_15894_AM_Discover_Reporting_Check_E2E_Reporting", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnInvestReporting();
            new ReportingInvestPage(driver).ordersReport()
                    .autoInvestmentReport()
                    .dividendReport()
                    .cashTransReport();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ARCD_15894_AM_Discover_Reporting_Check_E2E_Reporting",
                    "Error on IOS_ARCD_15894_AM_Discover_Reporting_Check_E2E_Reporting: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
