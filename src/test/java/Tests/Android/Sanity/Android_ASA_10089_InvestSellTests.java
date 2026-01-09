package Tests.Android.Sanity;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.FundsPage;
import Pages.Superapp.Android.ProductsPage;
import Pages.Superapp.Android.TradeInvestmentFundsPage;
import Tests.BaseTest;
import org.testng.annotations.Test;

import javax.mail.MessagingException;

public class Android_ASA_10089_InvestSellTests extends BaseTest {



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

}
