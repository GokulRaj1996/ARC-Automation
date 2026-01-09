package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_16406_Verify_International_TradeFunctionality_Discover;
import Pages.Superapp.SanityPages.ASA_16664_MyInvestments_VerifyIfUserIsAbleAddNewSARPortfolio;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_16664_UserAbleAddNewSARPortfolio extends BaseTest {
    ASA_16664_MyInvestments_VerifyIfUserIsAbleAddNewSARPortfolio myInvestmentsVerifyIfUserIsAbleAddNewSARPortfolio;
    ASA_16406_Verify_International_TradeFunctionality_Discover verifyInternationalTradeFunctionalityDiscover;

    @Test(description = " My Investments || Verify if user is able add new SAR portfolio")
    public void verify_MyInvestments_UserABleAddNewSARPortfolio() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("My Investments || Verify if user is able add new SAR portfolio", scriptname);
            verifyInternationalTradeFunctionalityDiscover = new ASA_16406_Verify_International_TradeFunctionality_Discover(driver);
            verifyInternationalTradeFunctionalityDiscover.verify_click_DiscoverBtn();
            myInvestmentsVerifyIfUserIsAbleAddNewSARPortfolio = new ASA_16664_MyInvestments_VerifyIfUserIsAbleAddNewSARPortfolio(driver)
                    .verify_Click_MyPortofolios_InvestmentFunds()
                    .verify_click_NewPortfolios()
                    .verify_click_InvestmentFundsBtn()
                    .verify_EnterPortfolio()
                    .verify_ViewOf_SAR_USD_CurrencyOptions()
                    .verify_ClickNextBtn()
                    .verify_SuccessfulMessagePage();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Add New SAR Portfolio", "Not able to createNew SAR Portfolio");
            throw new RuntimeException(e);
        }
    }
}
