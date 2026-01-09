package Tests.Android.NewSanity;

import Pages.Superapp.IOS.SuperAppLogin;
import Pages.Superapp.SanityPages.ASA_12565_IB_CashTransfer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_12565_IB_CashTransfer extends BaseTest {

    SuperAppLogin superapplogin;
    ReportManager ReportManager;
   

    ASA_12565_IB_CashTransfer verifyIBCashTransfer;



    @Test(priority = 1)
    public void verifyIBCashTransfer() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyIBCashTransfer = new ASA_12565_IB_CashTransfer(driver);
    	String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_IB_CashTransfer",scriptname);
            verifyIBCashTransfer.verifyIBCashTransfer();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_IB_CashTransfer",
                    "Error on Verify_IB_CashTransfer: /n" + e.getMessage());
            e.printStackTrace();

        }
    }



}
