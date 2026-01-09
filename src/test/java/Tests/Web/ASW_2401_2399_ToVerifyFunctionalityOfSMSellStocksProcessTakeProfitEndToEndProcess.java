package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_2401_2399_ToVerifyFunctionalityOfSMSellStocksProcessTakeProfitEndToEndProcess extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_2401_2399_ToVerifyFunctionalityOfSMSellStocksProcessTakeProfitEndToEndProcess() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_2401_2399_ToVerifyFunctionalityOfSMSellStocksProcessTakeProfitEndToEndProcess",scriptname);
            sideBarMenuPage.clickTradeButton();

            tradePage.selectStockForSell("RIBL");
            tradePage.validateTradeViewAfterStockSelectionForTakeProfitOrderType();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_2401_2399_ToVerifyFunctionalityOfSMSellStocksProcessTakeProfitEndToEndProcess",
                    "Error on ASW_2401_2399_ToVerifyFunctionalityOfSMSellStocksProcessTakeProfitEndToEndProcess: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
