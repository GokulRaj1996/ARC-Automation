package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.PortfoliosPage;
import Pages.Superapp.IOS.SaudiPortfolioPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17654_LB_VerifyUserNavigateToPortfolioFromDiscover extends BaseTest {

    @Test(description = "IOS_ASA_17654_LB_VerifyUserNavigateToPortfolioFromDiscover", groups = {"regression"})
    public void LB_VerifyUserNavigateToPortfolioFromDiscover() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_17654_LB_VerifyUserNavigateToPortfolioFromDiscover", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnSaudiMarketTab()
                    .clickOnMySaudiPortfolios();
            new SaudiPortfolioPage(driver)
                    .clickOnFirstPortfolio()
                    .verifyPortfolioHoldingsInfo();


            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17654_LB_VerifyUserNavigateToPortfolioFromDiscover",
                    "Error on IOS_ASA_17654_LB_VerifyUserNavigateToPortfolioFromDiscover: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
