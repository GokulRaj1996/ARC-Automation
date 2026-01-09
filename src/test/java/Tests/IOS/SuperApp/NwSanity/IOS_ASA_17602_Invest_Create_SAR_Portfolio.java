package Tests.IOS.SuperApp.NwSanity;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.InvestPortfolioPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17602_Invest_Create_SAR_Portfolio extends BaseTest {

	ReportManager reportManager;
    @Test(priority = 1,groups = {"regression"})
    public void createSarPortfolio() {
        String scriptName = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_17602_Invest_Create_SAR_Portfolio", scriptName);
            new HomePage(driver).clickOnAllPortfoliosBtn();
            new InvestPortfolioPage(driver).clickOnNewPortfolioBtn()
                    .createSarPortfolio("test");
            ReportManager.closeSurvey();
            new InvestPortfolioPage(driver).verifyOnSuccessMsg();
            new TopBar(driver).clickOnBackBtn().clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17602_Invest_Create_SAR_Portfolio"
                    , "Error on IOS_ASA_17602_Invest_Create_SAR_Portfolio: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
