package Tests.Android.Sanity;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.ProductsPage;
import Pages.Superapp.Android.TradePadSaudiPage;
import Pages.Superapp.Android.TradeSaudiMarketPage;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class  Android_ASA_9980_TradeSaudiMarketTests extends BaseTest {

    @Test(description = "Saudi Market || Trade || To validate Local Brokerage Trade (Buy/Sell) functionality for market order || Android || ASA-9970")
    public void buyMarketOrder() throws Exception{
        new Footer(driver).clickOnproducts();
        new ProductsPage(driver).clickOnSaudiMarket();
        new Footer(driver).clickOnTradeSaudiMarket();
        new TradeSaudiMarketPage(driver).searchForStock("1120")
                .selectFirstStock();
        new TradePadSaudiPage(driver).enterStockQuantity("1")
                .selectMarketPrice()
                .clickOnPlaceOrderBtn()
                .clickOnConfirmPlaceOrderBtn()
                .validateOnOrderConfirmation()
                .clickOnPlaceAnotherOrderBtn()
                .enterStockQuantity("1")
                .clickOnSellBtn()
                .selectMarketPrice()
                .clickOnPlaceOrderBtn()
                .clickOnConfirmPlaceOrderBtn()
                .validateOnOrderConfirmation()
                .clickOnGoToPortfolioBtn();
    }
    @Test(description = "Saudi Market || Trade || To validate Local Brokerage Trade (Buy/Sell) functionality for Limit order || Android || ASA-9980")
    public void buyLimitOrder() throws Exception{
        new Footer(driver).clickOnproducts();

        new ProductsPage(driver).clickOnSaudiMarket();
        new Footer(driver).clickOnTradeSaudiMarket();
        new TradeSaudiMarketPage(driver).searchForStock("1120")
                .selectFirstStock();
        new TradePadSaudiPage(driver).enterStockQuantity("1")
                .enterLimitPrice(System.getProperty("stockPrice"))
                .clickOnPlaceOrderBtn()
                .clickOnConfirmPlaceOrderBtn()
                .validateOnOrderConfirmation()
                .clickOnPlaceAnotherOrderBtn()
                .enterStockQuantity("1")
                .clickOnSellBtn()
                .enterLimitPrice(System.getProperty("stockPrice"))
                .clickOnPlaceOrderBtn()
                .clickOnConfirmPlaceOrderBtn()
                .validateOnOrderConfirmation()
                .clickOnGoToPortfolioBtn();
    }
}
