package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17512_IB_Verify_Trade_Buy_Order extends BaseTest {

    @Test(description = "IB||Trade || To verify the functionality of trade from || IOS|| ASA-17512")
    public void buyOrder() throws Exception {
        try {
            ReportManager.CreateResultFile("IB_Verify_Trade_Buy_Order", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnInternationalTab()
                    .clickOnExploreStocksBtn("global");
            new MarketsPage(driver)
//                    .clickOnInternationalTab()
                    .selectStock("1")
                    .clickOnTradeBtn("IB");
            new TradePadInternational(driver).clickOnQtyPlusBtn()
                    .enterStockPriceIOS(JsonReaderutils.getValueByKey("IOSData", "applePrice"))
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .clickOnViewActiveOrdersBtn();
            ReportManager.closeSurvey();
//            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
//            new TradePadInternational(driver).buyOrderWithDefaultSession();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IB_Verify_Trade_Buy_Order", "Error on IB_Verify_Trade_Buy_Order: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
