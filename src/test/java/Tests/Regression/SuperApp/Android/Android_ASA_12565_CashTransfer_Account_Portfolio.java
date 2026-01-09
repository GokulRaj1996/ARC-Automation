package Tests.Regression.SuperApp.Android;

import Pages.Regression.UCM.Android.UCM_Transaction_MasterPage;
import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_12565_CashTransfer_Account_Portfolio extends BaseTest {

    UCM_Transaction_MasterPage UCMTransactionMasterPage ;
    ReportManager ReportManager;

    @Test(priority = 1)
    public void InternalTransfer_ARC_IB_EUR() {

        UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_12565_InternalTransfer_ARC_IB_EUR",scriptname);
          //  UCMTransactionMasterPage.UCM_Tranactions("SuperAppDashboard","InternalTransfer", "ARC", "International Portfolios", "Portfolio1", "None","EUR");
            new TopBar(driver).checkAndDisableLiteMode();
          new CashTransfersPage(driver).CF_Tranactions("TradersMode","InternalTransfer","ARC","ARB Accounts","International Portfolios","","EUR");
            BaseTest.executionStatus="Success";
           // ReportManager.LogResult("micPass", "Android_UCM_6814_InternalTransfer_ARC_IB_EUR", "Android_UCM_6814_InternalTransfer_ARC_IB_EUR");
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_ASA_12565_InternalTransfer_ARC_IB_EUR",
                    "Error on Android_ASA_12565_InternalTransfer_ARC_IB_EUR : /n" + e.getMessage());
            e.printStackTrace();

        }

    }


}
