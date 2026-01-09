package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29028_CF_InternalTransfer_ARCToCF extends BaseTest {
    @Test
    public void verifyInternalTransferARCToCF() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29028_CF-InternalTransfer_ARCToCF", scriptName);
            new TopBar(driver).checkAndDisableLiteMode().selectProductOption("crowdfund");
            new CashTransfersPage(driver).CF_Tranactions("TradersMode", "InternalTransfer", "ARC", "CrowdFund", "CrowdFundPortfolio", "0901", "USD");
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on Android_ASA_29028_CF-InternalTransfer_ARCToCF", e.getMessage());
            e.printStackTrace();
        }
    }


}
