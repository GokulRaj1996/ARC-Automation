package Tests.Regression.SuperApp.Android;

import Helper.RandomStrings;
import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.InvestPortfolioPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25380_MF_CreateUSDPortfolio_ARB_WithoutLinkingAccount extends BaseTest {

    @Test(priority = 1)
    public void MF_CreateUSDPortfolio_ARB_WithoutLinkingAccount() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("MF_CreateUSDPortfolio_ARB_WithoutLinkingAccount", scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickonMyPortfolio();
            new InvestPortfolioPage(driver).clickOnCreateNewPortfolioButton()
                    .selectInvestPortfolio()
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
