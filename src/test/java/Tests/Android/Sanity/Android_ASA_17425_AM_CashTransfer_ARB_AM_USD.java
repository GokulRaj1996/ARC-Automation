package Tests.Android.Sanity;
import Pages.Superapp.SanityPages.ASA_17425_AM_CashTransfer_ARB_AM_USD;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_17425_AM_CashTransfer_ARB_AM_USD extends BaseTest {

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    ASA_17425_AM_CashTransfer_ARB_AM_USD verifyAMCashTransferARBAMUSD;

    @Test(priority = 1)
    public void verifyAMCashTransferSARFund() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyAMCashTransferARBAMUSD = new ASA_17425_AM_CashTransfer_ARB_AM_USD(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_AM_CashTransferSARFund",scriptname);
            verifyAMCashTransferARBAMUSD.verifyAMCashTransferARBAMUSD();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_AM_CashTransfer_ARB_AM_USD",
                    "Error on Verify_AM_CashTransfer_ARB_AM_USD: /n" + e.getMessage());
            e.printStackTrace();

        }
    }






}
