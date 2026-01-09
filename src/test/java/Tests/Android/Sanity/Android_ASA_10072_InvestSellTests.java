package Tests.Android.Sanity;

import Pages.Superapp.Android.*;
import Tests.BaseTest;
import org.testng.annotations.Test;

import javax.mail.MessagingException;

public class Android_ASA_10072_InvestSellTests extends BaseTest {

    @Test(description = "AM|| Sell || Verify if user is able to do full sell fund || Android view || ASA-10072")
    public void fullSellFund() throws MessagingException, InterruptedException {
        new Footer(driver).clickOnMarkets();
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



}
