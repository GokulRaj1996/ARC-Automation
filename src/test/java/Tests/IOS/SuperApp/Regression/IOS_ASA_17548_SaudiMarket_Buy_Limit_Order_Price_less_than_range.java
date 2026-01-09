package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17548_SaudiMarket_Buy_Limit_Order_Price_less_than_range extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "Saudi Market || Trade || To validate Local Brokerage Trade (Buy) functionality for Limit order || Android View || ASA-16316")
    public void buyLimitOrder() throws Exception {
    	ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Local_Buy_Limit_Order", scriptname);
            new Footer(driver).clickOnMarkets();
            new TopBar(driver).selectProductOption("all products");
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData","buyStock"))
                    .clickOnBuyStockBtn();
            new TradePadSaudiPage(driver).enterStockQuantity(JsonReaderutils.getValueByKey("IOSData","buyQty"))
                    .enterLimitPrice("1")
                    .clickOnPlaceOrderBtn()
                    .verifyOnPriceRangeErrorMsg()
                    .clickOK();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Local_Buy_Limit_Order",
                    "Error on Verify_Local_Buy_Limit_Order: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
