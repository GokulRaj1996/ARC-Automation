package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_16947_CashTransfer_SAR;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_16947_CashTransfer_SAR extends BaseTest {

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    ASA_16947_CashTransfer_SAR verifyCashTransferSAR;

    @Test(priority = 1)
    public void verifyCashTransferSAR() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyCashTransferSAR = new ASA_16947_CashTransfer_SAR(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_CashTransfer_SAR",scriptname);
            verifyCashTransferSAR.verifyCashTransferSAR();
       ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_CashTransfer_SAR",
                    "Error on Verify_CashTransfer_SAR: /n" + e.getMessage());
            e.printStackTrace();

        }
    }





}
