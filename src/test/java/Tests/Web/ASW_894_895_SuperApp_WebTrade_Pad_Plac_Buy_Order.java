package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_894_895_SuperApp_WebTrade_Pad_Plac_Buy_Order extends BaseTestWeb {
    @Test(priority = 1)
    public void placeOrder() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_894_SuperApp_WebTrade_Pad_Plac_Buy_Order",scriptname);
            sideBarMenuPage.clickTradeButton();

            tradePage.selectStockForBuy("RIBL");
            tradePage.validateTradeViewAfterStockSelection();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_894_SuperApp_WebTrade_Pad_Plac_Buy_Order",
                    "Error on ASW_894_SuperApp_WebTrade_Pad_Plac_Buy_Order: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
