package Tests.IOS.SuperApp.Regression;


import Helper.JsonReaderutils;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25426_IB_VAT_Commission_each_executed_quantity_in_Order extends BaseTest {
    ReportManager reportManager;
    @Test(description = "IB||Trade || To verify the functionality of trade from || IOS|| ASA-17512")
    public void toCheck_VAT_commission() throws Exception {
        try {
            ReportManager.CreateResultFile("IOS_ASA_25426_IB_VAT_Commission_each_executed_quantity_in_Order", this.getClass().getSimpleName());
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
            ReportManager.LogResult("micFail", "IOS_ASA_25426_IB_VAT_Commission_each_executed_quantity_in_Order", "IOS_ASA_25426_IB_VAT_Commission_each_executed_quantity_in_Order: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}

