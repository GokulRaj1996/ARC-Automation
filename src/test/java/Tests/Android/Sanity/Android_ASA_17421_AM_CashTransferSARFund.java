package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_17421_AM_CashTransferSARFund;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_17421_AM_CashTransferSARFund extends BaseTest {

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    ASA_17421_AM_CashTransferSARFund verifyAMCashTransferSARFund;

    @Test(priority = 1)
    public void verifyAMCashTransferSARFund() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyAMCashTransferSARFund = new ASA_17421_AM_CashTransferSARFund(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_AM_CashTransferSARFund",scriptname);
            verifyAMCashTransferSARFund.verifyAMCashTransferSARFund();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_AM_CashTransferSARFund",
                    "Error on Verify_AM_CashTransferSARFund: /n" + e.getMessage());
            e.printStackTrace();

        }
    }






}
