package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17659_IF_Sell_Partial extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IOS_ASA_17659_IF_Sell_Partial")
    public void partialSell() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_17659_IF_Sell_Partial", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new TopBar(driver).selectProductOption("investment fund");
            new HomePage(driver).clickOnAllPortfoliosBtn();
            new PortfoliosPage(driver)
                    .clickOnInvestFundPortfolioCard()
                    .selectPortfolioCurrency("SAR");
            new InvestPortfolioPage(driver)
                    .clickif_sell();
            new TradeInvestmentFundsPage(driver)
                    .enterAmount("sell", "2")
                    .clickOnSellReasonList()
                    .clickOnWalletPerformance()
                    .clickOnPlaceOrderBtn()
                    .clickOntermsCheckBox("sell")
                    .clickOnConfirmBtn()
                    .enterOtp()
                    .validateOnFeedbackSuccessTxt("Your redemption has been successfully");
            new Footer(driver).clickOnHome()
                    .clickOnHome();
            // verify full sell
            new TopBar(driver).selectProductOption("investment fund");
            new HomePage(driver).clickOnAllPortfoliosBtn();
            new PortfoliosPage(driver)
                    .clickOnInvestFundPortfolioCard()
                    .selectPortfolioCurrency("SAR");
            new InvestPortfolioPage(driver)
                    .clickif_sell();
            new TradeInvestmentFundsPage(driver)
                    .clickOnTotalUnits()
                    .clickOnSellReasonList()
                    .clickOnWalletPerformance()
                    .clickOnPlaceOrderBtn()
                    .clickOntermsCheckBox("sell");
                    //.clickOnConfirmBtn()
                    //.enterOtp()
                    //.validateOnFeedbackSuccessTxt("Your redemption has been successfully");

            /*new Footer(driver).clickOnHome()
                    .clickOnHome();*/
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17659_IF_Sell_Partial",
                    "Error on IOS_ASA_17659_IF_Sell_Partial: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}
