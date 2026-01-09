package Tests.Android.Sanity;

import Pages.Superapp.Android.*;
import Tests.BaseTest;
import org.testng.annotations.Test;

import javax.mail.MessagingException;

public class Android_ASA_10087_InvestSellTests extends BaseTest {

    @Test(description = "AM|| Sell || Verify if user is able to do full sell fund || Android view || ASA-10072")
    public void fullSellFund() throws MessagingException, InterruptedException {
        new Footer(driver).clickOnproducts();
        Thread.sleep(3000);
        new ProductsPage(driver).clickOnInvestmentFunds();
        new Footer(driver).clickOnPorfolios();
        new PortfoliosPage(driver).clickOnInvestmentFundsPortfolio("0");
        new InvestPortfolioPage(driver).swipeAndClickOnSell();
        new TradeInvestmentFundsPage(driver).clickOnMaxBtn("sell")
                .clickOnSellReasonList()
                .clickOnWalletPerformance()
                .clickOnPlaceOrderBtn()
                .clickOntermsCheckBox("sell")
                .clickOnConfirmBtn()
                .enterOtp()
                .validateOnRedeemSuccessTxt()
                .clickOnBackToProductsButton();
        /// otp to be added ///
    }
    @Test(description = "AM || Trade || To validate Partial Sell functionality for Fund || Android View || ASA-10087")
    public void partialSellFund() throws MessagingException, InterruptedException {
        new Footer(driver).clickOnproducts();
        new ProductsPage(driver).clickOnInvestmentFunds();
        new Footer(driver).clickOnPorfolios();
        new PortfoliosPage(driver).clickOnInvestmentFundsPortfolio("0");
        Thread.sleep(3000);
        new InvestPortfolioPage(driver).swipeAndClickOnSell();
        Thread.sleep(3000);
        new TradeInvestmentFundsPage(driver).enterAmount("sell","22")
                .clickOnSellReasonList()
                .clickOnWalletPerformance()
                .clickOnPlaceOrderBtn()
                .clickOntermsCheckBox("sell")
                .clickOnConfirmBtn()
                .enterOtp()
                .validateOnRedeemSuccessTxt()
                .clickOnBackToProductsButton();
        /// otp to be added ///
    }
    @Test(description = "Investment Fund || To validate Invest functionality Subscribe for High-Risk Fund || Android View || ASA-10089")
    public void highRiskInvest() throws MessagingException, InterruptedException {
        new Footer(driver).clickOnproducts();
        new ProductsPage(driver).clickOnInvestmentFunds();
        new Footer(driver).clickOnTradeInvestFunds();
        new FundsPage(driver).clickOnSearchFilterBtn()
                .selectCurrencyFilter("sar")
                .selectRiskFilter("high")
                .clickOnFilterConfirmBtn()
                .clickOnFirstFund();
        new TradeInvestmentFundsPage(driver).enterAmount("invest","10")
                .clickOnPlaceOrderBtn()
                .clickOnAcknowledgeBtn()
                .clickOntermsCheckBox("invest")
                .clickOnConfirmBtn()
                .enterOtp()
                .validateOnInvestSuccessTxt()
                .clickOnBackToProductsButton();
    }
    @Test(description = "Investment Fund || To validate Invest functionality Invest for Lower or equal Risk Fund || Android View || ASA-10091")
    public void lowRiskInvest() throws MessagingException, InterruptedException {
        new Footer(driver).clickOnproducts();
        new ProductsPage(driver).clickOnInvestmentFunds();
        new Footer(driver).clickOnTradeInvestFunds();
        new FundsPage(driver).clickOnSearchFilterBtn()
                .selectCurrencyFilter("sar")
                .selectRiskFilter("low")
                .clickOnFilterConfirmBtn()
                .clickOnFirstFund();
        new TradeInvestmentFundsPage(driver).enterAmount("invest","10")
                .clickOnPlaceOrderBtn()
                .clickOntermsCheckBox("invest")
                .clickOnConfirmBtn()
                . enterOtp()
                .validateOnInvestSuccessTxt()
                .clickOnBackToProductsButton();
    }
}
