package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.ReportingPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.SanityPages.ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReportIOS;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17239_Generate_Stock_transaction_report extends BaseTest {

    @Test(description = "IOS_ASA_17239_Generate_Stock_transaction_report")
    public void GenerateReport() throws Exception {
        try {
            ReportManager.CreateResultFile("IOS_ASA_17239_Generate_Stock_transaction_report", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnSaudiMarketTab()
                    .clickOnSaudiReporting();
            new ReportingPage(driver).localMarketReport();
            new TopBar(driver).clickOnBackBtn()
                    .clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17239_Generate_Stock_transaction_report",
                    "Error : IOS_ASA_17239_Generate_Stock_transaction_report" + e.getMessage());
            e.printStackTrace();
        }
    }
}
