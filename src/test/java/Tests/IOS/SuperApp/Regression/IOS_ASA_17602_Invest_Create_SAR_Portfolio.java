package Tests.IOS.SuperApp.Regression;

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
            new TopBar(driver).selectProductOption("investment fund");
            new HomePage(driver).clickOnAllPortfoliosBtn();
            new InvestPortfolioPage(driver)
                    .clickOnNewPortfolioBtn()
                    .clickif_funds()
                   // .clickif_confirm()
                  //  .clickif_submit()
                    .createSarPortfolioWithErrorHandling("ab","Portfolio name should be min 3 characters")
                    .createSarPortfolioWithErrorHandling("$$$","must include no special characters")
                    .clickBackButton();
            new InvestPortfolioPage(driver)
                    .clickOnNewPortfolioBtn()
                    .clickif_funds()
                    .createSarPortfolio("test");
            /*ReportManager.closeSurvey();
            new InvestPortfolioPage(driver).verifyOnSuccessMsg();*/
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17602_Invest_Create_SAR_Portfolio"
                    , "Error on IOS_ASA_17602_Invest_Create_SAR_Portfolio: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
