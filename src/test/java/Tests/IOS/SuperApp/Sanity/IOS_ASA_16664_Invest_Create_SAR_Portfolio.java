package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.InvestPortfolioPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_16664_Invest_Create_SAR_Portfolio extends BaseTest {

	ReportManager reportManager;
    @Test(priority = 1)
    public void createSarPortfolio() {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_16664_Invest_Create_SAR_Portfolio", scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnMyInvestmentPortfoliosBtn();
            new InvestPortfolioPage(driver).clickOnNewPortfolioBtn()
                    .createSarPortfolio("test");
            reportManager.closeSurvey();
            new InvestPortfolioPage(driver).verifyOnSuccessMsg();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_16664_Invest_Create_SAR_Portfolio"
                    , "Error on IOS_ASA_16664_Invest_Create_SAR_Portfolio: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
