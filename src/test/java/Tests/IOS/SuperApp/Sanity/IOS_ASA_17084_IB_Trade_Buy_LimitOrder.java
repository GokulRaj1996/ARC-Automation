package Tests.IOS.SuperApp.Sanity;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17084_IB_Trade_Buy_LimitOrder extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IB || Place order || Verify if user is able to place buy Limit order || IOS View || ASA-17084")
    public void buyOrder() {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("Buy_Limit_international_Order_IOS view_ASA_17084", scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnExploreStocksBtnIOS();
            new MarketsPage(driver)
                    .selectStock("1")
                    .clickOnBuyStockBtn();
            new TradePadInternational(driver).clickOnQtyPlusBtn()
                    .enterStockPriceIOS(JsonReaderutils.getValueByKey("IOSData","applePrice"))
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .clickOnViewActiveOrdersBtn();
            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
//            new TradePadInternational(driver).buyOrderWithDefaultSession();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Buy Limit international Order || IOS view|| ASA-17084", "Error on Verify Buy Limit international Order || IOS view || ASA-17084: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
