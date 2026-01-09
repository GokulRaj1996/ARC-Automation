package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25963_Verify_View_Downaload_MurabhaOverdraftHistoricalData_Discover extends BaseTest {
    @Test(description = " SP18 || Overdraft Reports in Murabaha Portfolio || Verify that User can \"View & Download\" Murabaha Overdraft historical data From Reporting Menu ")
    public void verify_ViewAndDownload_MurabhaOverdraft_Discover() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify_ViewAndDownload_MurabhaOverdraft_Discover", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).click_SM_Portfolio();
            new SaudiPortfolioPage(driver).selectSaudiPortfolio(0)
                    .clickOnReporting();
            new ReportingsPage(driver).clickOnMurabhaOverDraftUtilizationReport()
                    .datePicker_MurabhaViewAndDownloadUtilization("ThreeMonths")
                    .clickOnSave()
                    .clickOnSearchButton();
            new TopBar(driver).clickOnBackBtn().clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on verify_ViewAndDownload_MurabhaOverdraft_Discover", e.getMessage());
            e.printStackTrace();
        }

    }

}
