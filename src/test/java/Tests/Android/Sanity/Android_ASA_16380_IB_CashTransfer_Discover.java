package Tests.Android.Sanity;
import Pages.Superapp.SanityPages.ASA_16380_IB_CashTransfer_Discover;

import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_16380_IB_CashTransfer_Discover extends BaseTest{

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    ASA_16380_IB_CashTransfer_Discover verifyIBCashTransferDiscover;

    @Test(priority = 1)
    public void verifyIBCashTransferDiscover() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyIBCashTransferDiscover = new ASA_16380_IB_CashTransfer_Discover(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_IB_CashTransfer_Discover",scriptname);
            verifyIBCashTransferDiscover.verifyIBCashTransferDiscover();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_IB_CashTransfer_Discover",
                    "Error on Verify_IB_CashTransfer_Discover: /n" + e.getMessage());
            e.printStackTrace();

        }
    }





}
