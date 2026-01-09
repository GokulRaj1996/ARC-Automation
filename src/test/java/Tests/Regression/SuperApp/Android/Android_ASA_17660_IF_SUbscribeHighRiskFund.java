package Tests.Regression.SuperApp.Android;

import Helper.JsonReaderutils;
import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17660_IF_SUbscribeHighRiskFund extends BaseTest {
    ReportManager ReportManager;
    InvestPortfolioPage InvestPortfolioPage;
    TopBar TopBar;
CashTransfersPage cashTransfersPage;
    @Test(description = "InvestmentFunds_validatePartialSellfunctionality_ASA-16884")
    public void Subscribe_HighRiskFund() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        InvestPortfolioPage = new InvestPortfolioPage(driver);
        TopBar = new TopBar(driver);
        cashTransfersPage=new CashTransfersPage(driver);
        try {
            ReportManager.CreateResultFile("Android_ASA_17660_Investment_SubscribeHighRiskFund", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnInvestTab();
            InvestPortfolioPage.clickFirstPortfolio();
            InvestPortfolioPage.clickInvestBtn();
            InvestPortfolioPage.verify_DisplayMaxtBtn()
                    .clickMaxAmountBtn()
                    .clickChangeOfSource()
                    .selectTheSourceOfCash()
                    .clickAcknoweledge()
                    .clickPlaceOrderBtn()
                    .clickAcknoweledge()
                    .clickAcceptTerms()
                    .clickConfrimBtn()
                    .verify_landing_OTP_Page();
            TopBar.clickOnBackBtn();
            InvestPortfolioPage
                    .clickChangeOfSource()
                    .selectTheSourceOfCash()
                    .enterAmount(10)
                    .clickPlaceOrderBtn()
                    .clickAcknoweledge()
                    .clickAcceptTerms()
                    .clickConfrimBtn();
         cashTransfersPage.enterOtp();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Investment Funds || Sell || Investment_SubscribeHighRiskFund",
                    "Error Investment_SubscribeHighRiskFund: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}
