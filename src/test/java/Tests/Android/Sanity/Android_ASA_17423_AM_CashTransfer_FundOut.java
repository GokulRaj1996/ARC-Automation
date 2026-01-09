package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_17423_AM_CashTransfer_FundOut;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_17423_AM_CashTransfer_FundOut extends BaseTest {

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    ASA_17423_AM_CashTransfer_FundOut verifyAMCashTransferFundOut;

    @Test(priority = 1)
    public void verifyAMCashTransferFundOut() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyAMCashTransferFundOut = new ASA_17423_AM_CashTransfer_FundOut(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_AM_CashTransfer_FundOut",scriptname);
            verifyAMCashTransferFundOut.verifyAMCashTransferFundOut();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_AM_CashTransfer_FundOut",
                    "Error on Verify_AM_CashTransfer_FundOut: /n" + e.getMessage());
            e.printStackTrace();

        }
    }



}
