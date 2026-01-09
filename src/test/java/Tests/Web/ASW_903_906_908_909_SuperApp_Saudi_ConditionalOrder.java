package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_903_906_908_909_SuperApp_Saudi_ConditionalOrder extends BaseTestWeb {
    @Test(priority = 1)
    public void validateConditionalOrderView() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_903_906_908_909_SuperApp_Saudi_ConditionalOrder",scriptname);
            landingPage.clickStocksTab();
            stocksPage.selectSaudiFromStockView();
            stocksPage.selectStockFromStockView("2030-2030");
            stocksPage.clickBuyForSelectedStock();
//            tradePage.tradeView();
            tradePage.clickOrderType("Conditional");
            tradePage.validateConditionType();
            tradePage.validateCriteria();
            tradePage.enterConditionValueAndValidateExpiry("100");
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_903_906_908_909_SuperApp_Saudi_ConditionalOrder",
                    "Error on ASW_903_906_908_909_SuperApp_Saudi_ConditionalOrder: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
