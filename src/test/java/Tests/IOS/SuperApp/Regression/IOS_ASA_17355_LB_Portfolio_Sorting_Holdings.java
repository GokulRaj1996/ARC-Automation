package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.PortfoliosPage;
import Pages.Superapp.IOS.SaudiPortfolioPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17355_LB_Portfolio_Sorting_Holdings extends BaseTest {

    @Test(description = "IOS_ASA_17355_LB_Portfolio_Sorting_Holdings")
    public void viewMarketNews() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_17355_LB_Portfolio_Sorting_Holdings", scriptName);
            new HomePage(driver).clickOnSaudiPortfolio();
//            new SaudiPortfolioPage(driver).
            BaseTest.executionStatus = "Success";
//            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17355_LB_Portfolio_Sorting_Holdings",
                    "Error on IOS_ASA_17355_LB_Portfolio_Sorting_Holdings: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
