package Tests.IOS.SuperApp.Sanity;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17624_IB_Trade_Sell_LimitOrder extends BaseTest {
    ReportManager reportManager;
    @Test(description = "IB || Place order || Verify if user is able to place sell Limit order || IOS View",groups = {"regression"})
    public void sellIntMarketOrder() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("Sell_Limit_international_Order_IOS_ASA_17624", scriptname);
            new Footer(driver).clickOnDiscover();
            ReportManager.clickGotit();
            new DiscoverPage(driver)
                    .clickOnExploreStocksBtnIOS();
            ReportManager.clickSkip();
            new MarketsPage(driver)
                    .selectStock("1")
                    .clickOnSellBtn();
            new TradePadInternational(driver).clickOnQtyPlusBtn()
                    .enterStockPriceIOS(JsonReaderutils.getValueByKey("IOSData","applePrice"))
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .clickOnViewActiveOrdersBtn();
            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus="Success";

//            new TradePadInternational(driver).buyOrderWithDefaultSession();
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "Verify Sell Limit international Order || IOS view || ASA-17624", "Error on Verify Sell Limit international Order || IOS view || ASA-17624: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
