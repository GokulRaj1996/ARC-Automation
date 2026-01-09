package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25540_SaudiMarket_Buy_Market_order extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IOS_ASA_25540_SaudiMarket_Buy_Market_order")
    public void BuyMarketOrder() throws InterruptedException {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_25540_SaudiMarket_Buy_Market_order",scriptname);
            new Footer(driver).clickOnMarkets();
            new TopBar(driver).selectProductOption("all products");
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData","buyStock"))
                    .clickOnBuyStockBtn();
            new TradePadSaudiPage(driver).enterStockQuantity(JsonReaderutils.getValueByKey("IOSData","buyQty"))
                    .selectMarketPrice()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn("normal")
                    .validateOnOrderConfirmationIOS();
            ReportManager.clickNotNow();
            new TradePadSaudiPage(driver).clickOnGoToPortfolioBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25540_SaudiMarket_Buy_Market_order",
                    "Error on IOS_ASA_25540_SaudiMarket_Buy_Market_order: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
