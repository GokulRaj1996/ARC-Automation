package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29154_SaudiMarketEndtoEnd extends BaseTest {

    @Test(description = "IOS_ASA_29154_SaudiMarketEndtoEnd", groups = {"regression"})
    public void SaudiMarketEndtoEnd() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29154_SaudiMarketEndtoEnd", this.getClass().getSimpleName());
            new TopBar(driver).selectProductOption("Saudi Market");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData","sellStock"))
                    .clickOnBuyTogglTradere();
            new TradePadSaudiPage(driver).enterStockQuantity(JsonReaderutils.getValueByKey("IOSData","sellQty"))
                    .enterLimitPrice("4.10")
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn("stopLoss")
                    .verifyOnFeedBackTitle("Order successfully placed")
                    .clickOnViewActiveOrdersBtn();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29154_SaudiMarketEndtoEnd",
                    "Error on IOS_ASA_29154_SaudiMarketEndtoEnd: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
