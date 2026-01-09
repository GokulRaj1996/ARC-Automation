package Tests.IOS.SuperApp.Regression;

import Helper.RandomStrings;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.InvestPortfolioPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17603_Invest_Create_USD_Portfolio extends BaseTest {

    ReportManager ReportManager;

    @Test(priority = 1, groups = {"regression"})
    public void createUsdPortfolio() {
        String scriptName = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        try {
            Report.ReportManager.CreateResultFile("IOS_ASA_17603_Invest_Create_USD_Portfolio", scriptName);
            new TopBar(driver).selectProductOption("investment fund");
            new HomePage(driver).clickOnAllPortfoliosBtn();
            new InvestPortfolioPage(driver)
                    .clickOnNewPortfolioBtn()
                    .clickif_funds()
                    .createSarPortfolioWithErrorHandling("ab","Portfolio name should be min 3 characters")
                    .createSarPortfolioWithErrorHandling("$$$","must include no special characters")
                    .clickBackButton();
            new InvestPortfolioPage(driver)
                    .clickOnNewPortfolioBtn()
                    .clickif_funds()
                    .createUsdPortfolio("testUSD" + RandomStrings.GeneratingRandomNumbers(3));
            /*Report.ReportManager.closeSurvey();
            new InvestPortfolioPage(driver).verifyOnSuccessMsg();*/
            BaseTest.executionStatus = "Success";
            Report.ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "AM || My Investments || Verify if user is able add new USD portfolio || IOS view || ASA-17603"
                    , "Error on AM || My Investments || Verify if user is able add new USD portfolio || IOS view || ASA-17603: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
