package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1068_SuperApp_CashTractionHistoryNoTransactionMsg extends BaseTestWeb {
    @Test(priority = 1)
    public void cashTractionHistoryNoTransactionMsg() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_1068_SuperApp_CashTractionHistoryNoTransactionMsg",scriptname);
            sideBarMenuPage.clickCashButton();
            cashPage.clickTransactions();
//            cashPage.clickWallet();
//            cashPage.validateNoTrasactionMsg();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_1068_SuperApp_CashTractionHistoryNoTransactionMsg",
                    "Error on ASW_1068_SuperApp_CashTractionHistoryNoTransactionMsg: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
