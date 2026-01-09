package Tests.Android.Sanity;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.FundsPage;
import Pages.Superapp.Android.ProductsPage;
import Pages.Superapp.Android.TradeInvestmentFundsPage;
import Tests.BaseTest;
import org.testng.annotations.Test;

import javax.mail.MessagingException;

public class Android_ASA_10091_InvestSellTests extends BaseTest {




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
