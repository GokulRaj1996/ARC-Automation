package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.ReportingPage;
import Pages.Superapp.IOS.TopBar;
import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReportIOS;
import Report.ReportManager;
import Tests.BaseTest;

public class IOS_ASA_16671_Generate_OnLine_Statement_ReportIOS extends BaseTest {

    @Test(priority = 1)
    public void generateOnlineStatementReport() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_16671_Generate_OnLine_Statement_ReportIOS", scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnSaudiReporting();
            new ReportingPage(driver).onlineStatementReport();
            new TopBar(driver).clickOnBackBtn()
                    .clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_16671_Generate_OnLine_Statement_ReportIOS",
                    "Error on Generate Gain LossRepor: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
