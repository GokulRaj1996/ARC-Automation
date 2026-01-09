package Tests.IOS.SuperApp.NwSanity;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.ReportingPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17239_Generate_Stock_transaction_report extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IOS_ASA_17239_Generate_Stock_transaction_report")
    public void GenerateReport() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("IOS_ASA_17239_Generate_Stock_transaction_report", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnSaudiMarketTab()
                    .clickOnSaudiReporting();
            new ReportingPage(driver).localMarketReport();
            new TopBar(driver).clickOnBackBtn()
                    .clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "LB || Stock Transactions Report || Generate Stock transaction report || IOS View || ASA-17239",
                    "Error : LB || Stock Transactions Report || Generate Stock transaction report || IOS View || ASA-17239: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
