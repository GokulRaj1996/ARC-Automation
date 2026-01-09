package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.ReportingsPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_15917_Extras_Reports_HistoricalViewReport extends BaseTest {

    ReportManager ReportManager;

    @Test
    public void verify_Extras_HistoricalViewReport() {
        ReportManager = new ReportManager(driver);
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify_Extras_HistoricalViewReport", scriptName);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
            .clickOnHistoricalViewReports();
            new ReportingsPage(driver).selectFileType("PDF")
                    .selectProductType("Saudi Market")
                    .clickOnClear()
                    .selectFileType("PDF")
                    .selectProductType("All")
                    .clickOnViewReport();
            new TopBar(driver).clickOnBackBtn().clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on verify_Extras_HistoricalViewReport", e.getMessage());
            e.printStackTrace();
        }
    }
}
