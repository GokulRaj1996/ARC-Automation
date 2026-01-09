package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17686_SaudiMarket_Conditional_Order_Empty_Value extends BaseTest {
    ReportManager reportManager;

    @Test(description = "LB || Conditional Order || Create conditional order empty value - IOS View")
    public void conditionalOrder() throws InterruptedException {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            Report.ReportManager.CreateResultFile("SaudiMarket_Conditional_Order_Empty_Value", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver).clickOnMarkets();
            new TopBar(driver).selectProductOption("all products");
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData","buyStock"))
                    .clickOnBuyStockBtn();
            new TradePadSaudiPage(driver).enterStockQuantity(JsonReaderutils.getValueByKey("IOSData","buyQty"))
                    .selectMarketPrice()
                    .selectOrderType("conditional")
                    .selectConditionType()
                    .selectCondition()
                    .selectCriteria()
                    .clickOnPlaceOrderBtn();
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            Report.ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "SaudiMarket_Conditional_Order_Empty_Value",
                    "Error on SaudiMarket_Conditional_Order_Empty_Value: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
