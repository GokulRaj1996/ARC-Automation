package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_613_StopLossEndToEndProcess extends BaseTestWeb {
    @Test(priority = 1)
    public void stopLossEndToEndProcess() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_613_StopLossEndToEndProcess",scriptname);
            sideBarMenuPage.clickTradeButton();

            tradePage.selectStockForSell("RIBL");
            tradePage.clickOrderType("Stop Loss");
            tradePage.completeStopLossSellOrder();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_613_StopLossEndToEndProcess",
                    "Error on ASW_613_StopLossEndToEndProcess: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
