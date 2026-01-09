package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29024_CF_Withdraw_CF_ARB extends BaseTest {

    @Test
    public void CFWithdrawCashCFToARB() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29024_CF_Withdraw_CFToARB", scriptname);
            new TopBar(driver).checkAndDisableLiteMode().selectProductOption("crowdfund");
            new CashTransfersPage(driver).CF_Tranactions("TradersMode", "InternalTransfer", "CrowdFund", "ARB Accounts", "ARB Accounts", "0901", "USD");
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error On Withdraw Cash CF to ARB", e.getMessage());
            e.printStackTrace();
        }
    }

}
