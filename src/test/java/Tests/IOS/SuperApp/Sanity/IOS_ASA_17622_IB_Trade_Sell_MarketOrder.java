package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17622_IB_Trade_Sell_MarketOrder extends BaseTest {
    ReportManager reportManager;

    @Test(description = "International Brokerage || Place Order || Verify if user is able to place sell market order - IOS view || ASA-17622")
    public void sellIntMarketOrder() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("Sell_Market_international_Order_IOS_view_ASA_17622", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            reportManager.clickGotit();
            new DiscoverPage(driver)
                    .clickOnExploreStocksBtnIOS();
            reportManager.clickSkip();
            new MarketsPage(driver)
                    .selectStock("1")
                    .clickOnSellBtn();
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
            reportManager.LogResult("micFail", "Sell Market international Order || IOS view || ASA-17622", "Error on Verify Sell Market international Order || IOS view || ASA-17622: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
