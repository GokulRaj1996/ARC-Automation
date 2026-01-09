package Tests.IOS.SuperApp.Regression;

import Helper.RandomStrings;
import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.InvestPortfolioPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25375_MF_CreateUSDPortfolio_ARB_WithoutLinkingAccount extends BaseTest {

    @Test(priority = 1)
    public void MF_CreateUSDPortfolio_ARB_WithoutLinkingAccount() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("MF_CreateUSDPortfolio_ARB_WithoutLinkingAccount", scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnMyInvestmentPortfoliosBtn();
            new InvestPortfolioPage(driver).clickOnNewPortfolioBtn()
                    .createUsdPortfolio("testUSD" + RandomStrings.GeneratingRandomNumbers(3))
                    .clickOnProceedWithoutLinking();
                    ReportManager.closeSurvey();
            new InvestPortfolioPage(driver).verifyOnSuccessMsg();
            BaseTest.executionStatus = "Success";

            //BackToHome
            new Footer(driver).clickOnHome();

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "MF_CreateUSDPortfolio_ARB_WithoutLinkingAccount", "Error on MF_CreateUSDPortfolio_ARB_WithoutLinkingAccount: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
