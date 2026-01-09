package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_617_TakeProfitEndToEndProcess extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_617_TakeProfitEndToEndProcess() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_617_TakeProfitEndToEndProcess",scriptname);
            sideBarMenuPage.clickTradeButton();

            tradePage.selectStockForSell("RIBL");
            tradePage.clickOrderType("Take Profit");
            tradePage.completeTakeProfitSellOrder();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_617_TakeProfitEndToEndProcess",
                    "Error on ASW_617_TakeProfitEndToEndProcess: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
