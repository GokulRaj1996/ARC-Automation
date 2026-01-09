package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_28940_Holistic_View_Report extends BaseTest {

    @Test(description = "IOS_ASA_28940_Holistic_View_Report")
    public void researchReportDownloadBtn() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_28940_Holistic_View_Report", scriptName);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnSaudiMarketTab()
                   // .clickOnInternationalTab()
                   // .clickOnLocalBrokerageFinanceTab()
                    .clickOnExtrasTab()
                    .clickOnHolisticViewReport();
            new ReportingPage(driver).clickOnViewReportBtn();
            new TopBar(driver).clickOnDownloadBtn()
                    .clickOnNativeCloseBtn();
            new TopBar(driver).clickOnBackBtn()
                    .clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_28940_Holistic_View_Report",
                    "Error on IOS_ASA_28940_Holistic_View_Report: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
