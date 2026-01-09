package Tests.Android.NewSanity;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.InvestPortfolioPage;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17660_IF_SUbscribeHighRiskFund extends BaseTest {
    ReportManager ReportManager;
    InvestPortfolioPage InvestPortfolioPage;
    TopBar TopBar;

    @Test(description = "InvestmentFunds_validatePartialSellfunctionality_ASA-16884")
    public void Subscribe_HighRiskFund() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        InvestPortfolioPage = new InvestPortfolioPage(driver);
        TopBar = new TopBar(driver);
        try {
            ReportManager.CreateResultFile("Android_ASA_17660_Investment_SubscribeHighRiskFund", scriptname);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnInvestTab();
            InvestPortfolioPage.clickFirstPortfolio();
            InvestPortfolioPage.clickInvestBtn();
            InvestPortfolioPage.verify_DisplayMaxtBtn().clickMaxAmountBtn()
                    .clickChangeOfSource()
                    .selectTheSourceOfCash() .clickAcknoweledge()
                    .clickPlaceOrderBtn()
                    .clickAcknoweledge()
                    .clickAcceptTerms()
                    .clickConfrimBtn()
                    //TODO:Need to Enter Otp, Verify only for Landing the Otp Page
                    .verify_landing_OTP_Page();
            InvestPortfolioPage
                    .clickChangeOfSource()
                    .selectTheSourceOfCash()
                    .enterAmount(10)
                    .clickPlaceOrderBtn()
                    .clickAcknoweledge()
                    .clickAcceptTerms()
                    .clickConfrimBtn()
                    .verify_landing_OTP_Page();
            TopBar.clickOnBackBtn();

            BaseTest.executionStatus = "Success";
         TopBar.clickOnBackBtn().clickOnBackBtn().clickOnBackBtn().clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Investment Funds || Sell || Investment_SubscribeHighRiskFund",
                    "Error Investment_SubscribeHighRiskFund: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}
