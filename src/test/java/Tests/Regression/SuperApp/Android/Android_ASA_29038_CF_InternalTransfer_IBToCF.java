package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29038_CF_InternalTransfer_IBToCF extends BaseTest {
    @Test
    public void verifyInternalTransferIBToCF() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29030_CF-InternalTransfer_IBToCF", scriptName);
            new TopBar(driver).checkAndDisableLiteMode().selectProductOption("crowdfund");
            new CashTransfersPage(driver).CF_Tranactions("TradersMode","InternalTransfer","IB","CrowdFund","CrowdFundPortfolio","0901","USD");
            BaseTest.executionStatus = "success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error On Android_ASA_29030_CF-InternalTransfer_CFToARC", e.getMessage());
            e.printStackTrace();
        }
    }


}
