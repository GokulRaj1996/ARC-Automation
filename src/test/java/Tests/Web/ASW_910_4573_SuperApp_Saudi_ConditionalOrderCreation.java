package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_910_4573_SuperApp_Saudi_ConditionalOrderCreation extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_910_4573_SuperApp_Saudi_ConditionalOrderCreation() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_910_4573_SuperApp_Saudi_ConditionalOrderCreation",scriptname);
            landingPage.clickStocksTab();
            stocksPage.selectSaudiFromStockView();
            stocksPage.selectStockFromStockView("2030-2030");
            stocksPage.clickBuyForSelectedStock();
//            tradePage.tradeView();
            tradePage.clickOrderType("Conditional");
            tradePage.enterConditionValueAndValidateExpiry("100");
            tradePage.completeConditionalStockOrder();

            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_910_4573_SuperApp_Saudi_ConditionalOrderCreation",
                    "Error on ASW_910_4573_SuperApp_Saudi_ConditionalOrderCreation: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
