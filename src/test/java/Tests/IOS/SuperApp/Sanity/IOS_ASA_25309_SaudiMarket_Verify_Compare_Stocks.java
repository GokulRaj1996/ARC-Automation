package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25309_SaudiMarket_Verify_Compare_Stocks extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IOS_ASA_25276_SaudiMarket_Verify_Compare_Stocks")
    public void verifyOnTradeBackButton() throws Exception {
    	reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            reportManager.CreateResultFile("IOS_ASA_25276_SaudiMarket_Verify_Compare_Stocks", scriptname);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).clickOnSaudiTab()
                    .clickOnStock("1")
                    .clickOnSaudiStockDetails("1");
            new StockDetailsPage(driver).clickOnSaudiCompareBtn();
            new TradePadSaudiPage(driver).clickOnStock("2");
            new CompareStocksPage(driver).verifyOnPlaceOrderBtn();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn()
                    .clickOnBackBtn()
                    .clickOnBackBtn();
            new Footer(driver).clickOnHome();
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "IOS_ASA_25276_SaudiMarket_Verify_Compare_Stocks",
                    "Error on IOS_ASA_25276_SaudiMarket_Verify_Compare_Stocks: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
