package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17525_IB_Trade_Insufficient_Cash_MarketOrder extends BaseTest {

    @Test(description = "IOS_ASA_17525_IB_Trade_Insufficient_Cash_MarketOrder",groups = {"regression"})
    public void insufficientCashMarketOrder() throws Exception {
        String scriptName = this.getClass().getSimpleName();

        try {
            ReportManager.CreateResultFile("IOS_ASA_17525_IB_Trade_Insufficient_Cash_MarketOrder", scriptName);
            new TopBar(driver).selectProductOption("all products");
            new Footer(driver).clickOnTradeBtn("Global");
            new MarketsPage(driver)
                    .selectStock("4");
            new TradePadInternational(driver).clickOnMarketPriceTab()
                    .enterStockQuantityIOS("999999")
                    .verifyInsufficientTxt();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackTradeBtn()
                    .clickOnBackBtn();
            new TopBar(driver).verifyOnHomeScreen();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17525_IB_Trade_Insufficient_Cash_MarketOrder",
                    "Error on IOS_ASA_17525_IB_Trade_Insufficient_Cash_MarketOrder: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
