package Tests.IOS.SuperApp.Regression;

import Helper.RandomStrings;
import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.InvestPortfolioPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25377_MF_CreateUSDPortfolio_ARB_CheckUSDAccountsExisting extends BaseTest {

    @Test(priority = 1)
    public void MF_CreateUSDPortfolio_ARB_CheckUSDAccountsExisting() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("MF_CreateUSDPortfolio_ARB_CheckUSDAccountsExisting", scriptname);

            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnMyInvestmentPortfoliosBtn();
            new InvestPortfolioPage(driver).clickOnNewPortfolioBtn()
                    .createUsdPortfolio("testUSD" + RandomStrings.GeneratingRandomNumbers(3))
                    .validateCurrentAccount();
            BaseTest.executionStatus = "Success";

            //BackToHome
            new InvestPortfolioPage(driver).clickOnX();
            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();



            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "MF_CreateUSDPortfolio_ARB_CheckUSDAccountsExisting", "Error on MF_CreateUSDPortfolio_ARB_CheckUSDAccountsExisting: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
