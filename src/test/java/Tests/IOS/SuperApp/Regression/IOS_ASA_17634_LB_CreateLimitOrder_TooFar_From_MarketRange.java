package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17634_LB_CreateLimitOrder_TooFar_From_MarketRange extends BaseTest {
    @Test(description = "IOS_ASA_17634_LB_CreateLimitOrder_TooFar_From_MarketRange")
    public void LB_CreateLimitOrder_TooFar_From_MarketRange() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_17634_LB_CreateLimitOrder_TooFar_From_MarketRange", this.getClass().getSimpleName());
            new Footer(driver).clickOnMarkets();
            new TopBar(driver).selectProductOption("all products");
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData","buyStock"))
                    .clickOnBuyStockBtn();
            new TradePadSaudiPage(driver).clickOnPlusBtnEditPage()
                    .enterLimitPrice("5000")
                    .clickOnPlaceOrderBtn()
                    .ValidateTheMessage("Price limit is too far away from market price.")
                    .clickOK();
            new TopBar(driver).clickOnBackTradeBtn();
            new HomePage(driver).validateOnHomeScrExist();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17634_LB_CreateLimitOrder_TooFar_From_MarketRange",
                    "Error on IOS_ASA_17634_LB_CreateLimitOrder_TooFar_From_MarketRange: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
