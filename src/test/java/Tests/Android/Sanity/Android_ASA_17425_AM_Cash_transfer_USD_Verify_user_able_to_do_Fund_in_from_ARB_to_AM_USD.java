package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_17425_AMCashTransfer_FundIn_ARB_AM_USD;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17425_AM_Cash_transfer_USD_Verify_user_able_to_do_Fund_in_from_ARB_to_AM_USD extends BaseTest {

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    ASA_17425_AMCashTransfer_FundIn_ARB_AM_USD veirfyFundInARB;

    @Test(priority = 1)
    public void verifyExploreSector() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        veirfyFundInARB = new ASA_17425_AMCashTransfer_FundIn_ARB_AM_USD(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Explore_Sector",scriptname);
           veirfyFundInARB.verifyExploreSectorFunctionality();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Explore_Sector",
                    "Error on Verify_Explore_Sector: /n" + e.getMessage());
            e.printStackTrace();

        }
    }



}
