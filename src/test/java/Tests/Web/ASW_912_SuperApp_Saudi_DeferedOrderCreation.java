package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_912_SuperApp_Saudi_DeferedOrderCreation extends BaseTestWeb {
    @Test(priority = 1)
    public void validateConditionalOrderView() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_912_SuperApp_Saudi_DeferedOrderCreation",scriptname);
            landingPage.clickStocksTab();
            stocksPage.selectSaudiFromStockView();
            stocksPage.selectStockFromStockView("2030-2030");
            stocksPage.clickBuyForSelectedStock();
//            tradePage.tradeView();
          tradePage.clickOrderType("Deferred");
          tradePage.completeConditionalStockOrder();

            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_912_SuperApp_Saudi_DeferedOrderCreation",
                    "Error on ASW_912_SuperApp_Saudi_DeferedOrderCreation: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
