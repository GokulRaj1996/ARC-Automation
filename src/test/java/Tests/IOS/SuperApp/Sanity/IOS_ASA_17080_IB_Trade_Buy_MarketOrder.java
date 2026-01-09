package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17080_IB_Trade_Buy_MarketOrder extends BaseTest {
    ReportManager reportManager;

    @Test(description = "International Brokerage || Place Order || Verify if user is able to place buy market order - IOS view || ASA-17080")
    public void buyOrder() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("Buy_Market_international_Order_IOS", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnExploreStocksBtnIOS();
            new MarketsPage(driver)
                    .selectStock("1")
                    .clickOnBuyStockBtn();
            new TradePadInternational(driver).clickOnQtyPlusBtn()
                    .clickOnMarketPriceTab()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .clickOnViewActiveOrdersBtn();
            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
//            new TradePadInternational(driver).buyOrderWithDefaultSession();
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "Verify Buy Market international Order || IOS view", "Error on Verify Buy Market international Order || IOS view: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
