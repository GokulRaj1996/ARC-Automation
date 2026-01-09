package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29034_CF_InternalTransfer_LBToCF extends BaseTest {
    @Test
    public void verifyInternalTransferLBToCF() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29034_CF-InternalTransfer_LBToCF", scriptName);
                 new TopBar(driver).checkAndDisableLiteMode().selectProductOption("crowdfund");
            new CashTransfersPage(driver).CF_Tranactions("TradersMode","InternalTransfer","LB","CrowdFund","CrowdFundPortfolio","0901","USD");
            BaseTest.executionStatus = "success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error On Android_ASA_29034_CF-InternalTransfer_LBToCF", e.getMessage());
            e.printStackTrace();
        }
    }


}
