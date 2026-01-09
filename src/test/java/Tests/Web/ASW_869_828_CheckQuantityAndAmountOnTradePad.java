package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_869_828_CheckQuantityAndAmountOnTradePad extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_869_828_CheckQuantityAndAmountOnTradePad() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_869_828_CheckQuantityAndAmountOnTradePad",scriptname);
            sideBarMenuPage.clickTradeButton();

            tradePage.selectStockForSell("RIBL");
            tradePage.validateQuantityFunctionality();
            tradePage.validateAmountFunctionality();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_869_828_CheckQuantityAndAmountOnTradePad",
                    "Error on ASW_869_828_CheckQuantityAndAmountOnTradePad: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
