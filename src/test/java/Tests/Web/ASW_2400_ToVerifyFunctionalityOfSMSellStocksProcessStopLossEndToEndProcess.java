package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_2400_ToVerifyFunctionalityOfSMSellStocksProcessStopLossEndToEndProcess extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_2400_ToVerifyFunctionalityOfSMSellStocksProcessStopLossEndToEndProcess() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_2400_ToVerifyFunctionalityOfSMSellStocksProcessStopLossEndToEndProcess",scriptname);
            sideBarMenuPage.clickTradeButton();

            tradePage.selectStockForSell("RIBL");
//            tradePage.validateTradeViewAfterStockSelectionForConditionalOrderType();
            tradePage.validateTradeViewAfterStockSelectionForStopLossOrderType();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_2400_ToVerifyFunctionalityOfSMSellStocksProcessStopLossEndToEndProcess",
                    "Error on ASW_2400_ToVerifyFunctionalityOfSMSellStocksProcessStopLossEndToEndProcess: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
