package Tests.Android.Sanity;

import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.InvestPortfolioPage;
import Pages.Superapp.IOS.TradeInvestmentFundsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_16884_IF_Sell_Partial extends BaseTest {
    ReportManager reportManager;

    @Test(description = "InvestmentFunds_validatePartialSellfunctionality_ASA-16884")
    public void partialSell() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("Android_ASA_16884_IF_Sell_Partial", scriptname);
            new HomePage(driver).clickOnInvestFundsTab()
            .clickOnInvestPortfolio();
            new InvestPortfolioPage(driver).clickOnSellBtn();
            new TradeInvestmentFundsPage(driver).enterAmount("sell","10")
                    .clickOnSellReasonList()
                    .clickOnWalletPerformance()
                    .clickOnPlaceOrderBtn()
                    .clickOntermsCheckBox("sell")
                    .clickOnConfirmBtn()
                    .enterOtp()
                    .clickOnDoneBtn();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        }catch (Exception e) {
            reportManager.LogResult("micFail", "Verify Investment Funds || Sell || To validate Partial Sell functionality for Fund - IOS View || ASA-16903",
                    "Error on Verify Investment Funds || Sell || To validate Partial Sell functionality for Fund - IOS View || ASA-16903: /n" + e.getMessage());
            e.printStackTrace();
        }
}

}
