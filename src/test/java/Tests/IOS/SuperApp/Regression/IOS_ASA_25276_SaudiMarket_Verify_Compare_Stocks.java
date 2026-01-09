package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25276_SaudiMarket_Verify_Compare_Stocks extends BaseTest {

    @Test(description = "IOS_ASA_25276_SaudiMarket_Verify_Compare_Stocks")
    public void verifyOnTradeBackButton() {
        String scriptName = this.getClass().getSimpleName();
        try {

            ReportManager.CreateResultFile("IOS_ASA_25276_SaudiMarket_Verify_Compare_Stocks", scriptName);

            new Footer(driver).clickOnMarkets();
            new TopBar(driver).selectProductOption("all products");
            new MarketsPage(driver).clickOnSaudiTab()
                    .clickOnStock("1")
                    .clickOnExpandIcon();
//                    .clickOnSaudiStockDetails("0");
            new StockDetailsPage(driver).clickOnSaudiCompareBtn();
            new TradeSaudiMarketPage(driver).clickOnAllStocksTab();
            new TradePadSaudiPage(driver).clickOnStock("2");
            new CompareStocksPage(driver).verifyOnPlaceOrderBtn();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn()
                    .clickOnBackBtn()
                    .clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25276_SaudiMarket_Verify_Compare_Stocks",
                    "Error on IOS_ASA_25276_SaudiMarket_Verify_Compare_Stocks: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
