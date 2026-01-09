package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_897_PlaceSellOrderWithAllOrderType extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_897_PlaceSellOrderWithAllOrderType() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_897_PlaceSellOrderWithAllOrderType",scriptname);


            sideBarMenuPage.clickTradeButton();

            tradePage.selectStockForBuy("RIBL");
            tradePage.validateTradeViewAfterStockSelectionForConditionalOrderType();

            landingPage.clickStocksTab();
            stocksPage.selectSaudiFromStockView();
            stocksPage.selectStockFromStockView("1113-1113");
            stocksPage.clickBuyForSelectedStock();
//            tradePage.tradeView();
            tradePage.clickOrderType("Deferred");
            tradePage.completeConditionalStockOrder();

            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_897_PlaceSellOrderWithAllOrderType",
                    "Error on ASW_897_PlaceSellOrderWithAllOrderType: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
