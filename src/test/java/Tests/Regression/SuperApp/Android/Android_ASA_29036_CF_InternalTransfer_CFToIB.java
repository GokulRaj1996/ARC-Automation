package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.CashTransfersPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29036_CF_InternalTransfer_CFToIB extends BaseTest {
    @Test
    public void verifyInternalTransferCFToIB() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29036_CF_InternalTransfer_CFToIB", scriptName);
                     new TopBar(driver).checkAndDisableLiteMode().selectProductOption("crowdfund");
            new CashTransfersPage(driver).CF_Tranactions("TradersMode","InternalTransfer","CrowdFund","IB","CrowdFundPortfolio","0901","USD");
            BaseTest.executionStatus = "success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error On Android_ASA_29036_CF_InternalTransfer_CFToIB", e.getMessage());
            e.printStackTrace();
        }
    }


}
