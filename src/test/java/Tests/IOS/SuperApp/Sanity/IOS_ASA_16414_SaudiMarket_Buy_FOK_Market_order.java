package Tests.IOS.SuperApp.Sanity;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_16414_SaudiMarket_Buy_FOK_Market_order extends BaseTest {
    @Test(description = "IOS_ASA_16414_SaudiMarket_Buy_FOK_Market_order")
    public void buyFokMarketOrder() throws InterruptedException {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_16414_SaudiMarket_Buy_FOK_Market_order", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnExploreSaudiStocksIOS();
            new MarketsPage(driver)
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData","buyStock"))
                    .clickOnBuyStockBtn();
//            new Footer(driver).clickOnMarkets();
//            new MarketsPage(driver).clickOnSkipBtn()
//                    .clickOnSaudiTab()
//                    .selectStockIOS("3")
//                    .clickOnBuyStockBtn();
            new TradePadSaudiPage(driver).enterStockQuantity(JsonReaderutils.getValueByKey("IOSData","buyQty"))
                    .selectMarketPrice()
                    .selectFillOrKill()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn("normal")
                    .clickOnNotNowBtn()
                    .clickOnViewActiveOrdersBtn();
            BaseTest.executionStatus="Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_16414_SaudiMarket_Buy_FOK_Market_order",
                    "Error on IOS_ASA_16414_SaudiMarket_Buy_FOK_Market_order: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}