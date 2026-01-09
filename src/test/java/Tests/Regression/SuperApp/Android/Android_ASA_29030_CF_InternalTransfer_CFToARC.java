package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29030_CF_InternalTransfer_CFToARC extends BaseTest {
    @Test
    public void verifyInternalTransferCFToARC() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29030_CF-InternalTransfer_CFToARC", scriptName);
            new TopBar(driver).checkAndDisableLiteMode().checkAndDisableLiteMode().selectProductOption("crowdfund");
            new CashTransfersPage(driver).CF_Tranactions("TradersMode","WithDraw","CrowdFund","ARC","Alrajhi capital account","0901","USD");
            BaseTest.executionStatus = "success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error On Android_ASA_29030_CF-InternalTransfer_CFToARC", e.getMessage());
            e.printStackTrace();
        }
    }


}
