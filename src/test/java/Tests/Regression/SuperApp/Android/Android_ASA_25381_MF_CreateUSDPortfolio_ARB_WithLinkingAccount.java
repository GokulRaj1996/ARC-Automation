package Tests.Regression.SuperApp.Android;

import Helper.RandomStrings;
import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.InvestPortfolioPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25381_MF_CreateUSDPortfolio_ARB_WithLinkingAccount extends BaseTest {

    @Test(priority = 1)
    public void MF_CreateUSDPortfolio_ARB_WithLinkingAccount() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("MF_CreateUSDPortfolio_ARB_WithLinkingAccount", scriptname);

            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnMyInvestmentPortfoliosBtn();
            new InvestPortfolioPage(driver).clickOnNewPortfolioBtn()
                    .createUsdPortfolio("testUSD" + RandomStrings.GeneratingRandomNumbers(3))
                    .clickOnProceedWithLinking()
                    .clickOnConfirmNewPortfolio();
            ReportManager.closeSurvey();
            new InvestPortfolioPage(driver).verifyOnSuccessMsg();
            BaseTest.executionStatus = "Success";
            //BackToHome
            new Footer(driver).clickOnHome();

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "MF_CreateUSDPortfolio_ARB_WithLinkingAccount", "Error on MF_CreateUSDPortfolio_ARB_WithLinkingAccount: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
