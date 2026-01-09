package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_887_824_CheckOrderConfirmationScreeDetailsWithConditionalOrderBuyAndSellOrder extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_887_824_CheckOrderConfirmationScreeDetailsWithConditionalOrderBuyAndSellOrder() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_887_824_CheckOrderConfirmationScreeDetailsWithConditionalOrderBuyAndSellOrder",scriptname);
            sideBarMenuPage.clickTradeButton();

            tradePage.selectStockForBuy("RIBL");
            tradePage.validateTradeViewAfterStockSelectionForConditionalOrderType();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_887_824_CheckOrderConfirmationScreeDetailsWithConditionalOrderBuyAndSellOrder",
                    "Error on ASW_887_824_CheckOrderConfirmationScreeDetailsWithConditionalOrderBuyAndSellOrder: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
