package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17628_SaudiMarket_Sell_Non_Holdings extends BaseTest {

    @Test(description = "LB || Tradepad || Create a sell market order in case user has no stocks to sell || IOS View")
    public void sellNonHoldings() throws InterruptedException {
        try {
            ReportManager.CreateResultFile("sellNonHoldings", this.getClass().getSimpleName());
            new Footer(driver).clickOnTradeBtn("Local");
          new TradeSaudiMarketPage(driver).clickOnAllStocksTab();
            new MarketsPage(driver)
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData", "nonHolding"));
            new TradePadSaudiPage(driver).enterStockQuantity(JsonReaderutils.getValueByKey("IOSData", "sellQty"))
                    .clickOnSellBtn()
                    .validateWarningMssgNoStocks()
                    .validateSellBTNIsDisabled();
            new TopBar(driver).clickOnBackBtn()
                    .clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify sellNonHoldings",
                    "Error on Verify sellNonHoldings: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
