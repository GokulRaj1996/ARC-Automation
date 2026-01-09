package Tests.Android.Sanity;

import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.ProductsPage;
import Pages.Superapp.Android.TradePadSaudiPage;
import Pages.Superapp.Android.TradeSaudiMarketPage;

public class Android_ASA_9970_TradeSaudiMarketTests extends BaseTest {

    @Test(description = "Saudi Market || Trade || To validate Local Brokerage Trade (Buy/Sell) functionality for market order || Android || ASA-9970")
    public void buyMarketOrder() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        try {

            ReportManager.CreateResultFile("SM_Trade_Buy/Sell_MarketPrice", scriptName);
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
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test(description = "Saudi Market || Trade || To validate Local Brokerage Trade (Buy/Sell) functionality for Limit order || Android || ASA-9980")
    public void buyLimitOrder() throws Exception {
        try {
            String scriptName = this.getClass().getSimpleName();
            ReportManager.CreateResultFile("SM_Trade_Buy/Sell_LimitPrice", scriptName);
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
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
