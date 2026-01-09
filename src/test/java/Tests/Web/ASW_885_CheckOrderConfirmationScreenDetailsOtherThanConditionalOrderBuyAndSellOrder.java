package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_885_CheckOrderConfirmationScreenDetailsOtherThanConditionalOrderBuyAndSellOrder extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_885_CheckOrderConfirmationScreenDetailsOtherThanConditionalOrderBuyAndSellOrder() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_885_CheckOrderConfirmationScreenDetailsOtherThanConditionalOrderBuyAndSellOrder",scriptname);
            sideBarMenuPage.clickTradeButton();

            tradePage.selectStockForBuy("RIBL");
            tradePage.validateInactiveBuyStock();
            tradePage.cancelBuyStock();
            tradePage.validateTradeViewAfterStockSelection();

            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_885_CheckOrderConfirmationScreenDetailsOtherThanConditionalOrderBuyAndSellOrder",
                    "Error on ASW_885_CheckOrderConfirmationScreenDetailsOtherThanConditionalOrderBuyAndSellOrder: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}