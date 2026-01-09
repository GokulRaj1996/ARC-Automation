package Tests.Regression.SuperApp.Android;

import Helper.RandomStrings;
import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.InvestPortfolioPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25379_MF_CreateUSDPortfolio_ARB_WhenNoUSDAccount extends BaseTest {

    @Test(priority = 1)
    public void MF_CreateUSDPortfolio_ARB_WhenNoUSDAccount() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("MF_CreateUSDPortfolio_ARB_WhenNoUSDAccount", scriptname);
//            new HomePage(driver).clickOnInvestTab().scrollToMarkets().swipeTillNewPortfolioBTN();


            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnMyInvestmentPortfoliosBtn();
            new InvestPortfolioPage(driver).clickOnNewPortfolioBtn()
                    .createUsdPortfolio("testUSD" + RandomStrings.GeneratingRandomNumbers(3));

            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "MF_CreateUSDPortfolio_ARB_WhenNoUSDAccount", "Error on MF_CreateUSDPortfolio_ARB_WhenNoUSDAccount: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
