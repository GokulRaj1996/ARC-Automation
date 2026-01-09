package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17605_SaudiMarket_Buy_FOK_Market_order extends BaseTest {
    @Test(description = "buyFokMarketOrder",
    groups = {"regression"})
    public void buyFokMarketOrder() throws InterruptedException {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("buyFokMarketOrder", scriptName);
            new TopBar(driver).selectProductOption("all products");
            new Footer(driver)
                    .clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnSaudiMarketTab()
                    //.clickOnSMViewMore()
                    .clickOnExploreSaudiStocksIOS();
            new MarketsPage(driver)
                    .searchAndClickOnStock("1030")
                    .clickOnBuyStockBtn();
//            new Footer(driver).clickOnMarkets();
//            new MarketsPage(driver).clickOnSkipBtn()
//                    .clickOnSaudiTab()
//                    .selectStockIOS("3")
//                    .clickOnBuyStockBtn();
            new TradePadSaudiPage(driver).enterStockQuantity("1")
                    .selectMarketPrice()
                    .clickOnValidity_DropDown()
                    .selectValidity(3)
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn("normal")
                    .clickOnNotNowBtn()
                    .clickOnViewActiveOrdersBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "buyFokMarketOrder",
                    "Error on buyFokMarketOrder: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
