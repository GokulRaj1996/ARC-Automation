package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25974_Verify_View_Downaload_MurabhaOverdraft extends BaseTest {
    @Test(description = " Overdraft Reports in Murabaha Portfolio || Verify that User can \"View & Download\" Murabaha Overdraft historical data From Portfolios Section ")
    public void verify_ViewAndDownload_MurabhaOverdraft() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify_ViewAndDownload_MurabhaOverdraft", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new HomePage(driver).clickOnAllPortfolios();
            new SaudiPortfolioPage(driver).selectSaudiPortfolio(0)
                    .clickOnReporting();
            new ReportingsPage(driver).clickOnMurabhaOverDraftUtilizationReport()
                    .datePicker_MurabhaViewAndDownloadUtilization("MaximumThreeMonths")
                    .clickOnCancel()
                    .datePicker_MurabhaViewAndDownloadUtilization("ThreeMonths")
                    .clickOnSave()
                    .clickOnSearchButton();
            new TopBar(driver).clickOnBackBtn();
            new ReportingsPage(driver).clickOnClearButton();
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on verify_ViewAndDownload_MurabhaOverdraft", e.getMessage());
            e.printStackTrace();
        }

    }

}
