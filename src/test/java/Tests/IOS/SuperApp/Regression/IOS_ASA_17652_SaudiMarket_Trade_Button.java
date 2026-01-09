package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17652_SaudiMarket_Trade_Button extends BaseTest {

    @Test(description = "LB || Trade pad || Trade for Saudi market from Trade button || iOS")
    public void verifyTradeButton() throws InterruptedException {
        try {
            ReportManager.CreateResultFile("verifyTradeButton", this.getClass().getSimpleName());
            new Footer(driver).clickOnMarkets();
            new TopBar(driver).selectProductOption("all products");
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData","buyStock"))
                    .clickOnTradeBtn("LB");
            new TradePadSaudiPage(driver).clickOnSellBtn().verifyOnTradePade();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", " validate Local Brokerage Trade (Buy) functionality for Market order || IOS View || ASA-16317",
                    "Error on  validate Local Brokerage Trade (Buy) functionality for Market order || IOS View || ASA-16317: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
