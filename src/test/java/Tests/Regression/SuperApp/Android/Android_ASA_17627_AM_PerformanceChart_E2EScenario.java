package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.InvestPortfolioPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import javax.annotation.Priority;

public class Android_ASA_17627_AM_PerformanceChart_E2EScenario extends BaseTest {

    HomePage homePage;
    InvestPortfolioPage investPortfolioPage;
    ReportManager ReportManager;

    @Test(description = "ASA-17627_AM_PerformanceChart_E2E_Scenario")
    public void verify_AM_PerformanceChart_E2E_Scenario() throws Exception {

        homePage = new HomePage(driver);
        investPortfolioPage = new InvestPortfolioPage(driver);
        ReportManager = new ReportManager(driver);
        String scriptName = this.getClass().getSimpleName();
        try {
            Report.ReportManager.CreateResultFile("AM_PerformanceChart_E2E_Scenario", scriptName);
            homePage.clickOnInvestFundsTab()
                    .clickOnFirstInvestPortfolio();
            investPortfolioPage.clickPerformanceChartIcon()
                    .verify_PerformanceChart("1Week")
                    .verify_PerformanceChart("1Month")
                    .verify_PerformanceChart("2Month")
                    .verify_PerformanceChart("3Month")
                    .clickCrossIcon();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
           ReportManager.LogResult("micFail", "Error on Verify_AM_PerformanceChart_E2E_Scenario", e.getMessage());
            e.printStackTrace();
        }

    }
}
