package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_16359_IB_Stocks_Discover;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_16359_IB_Stocks_Discover extends BaseTest {
    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;


    ASA_16359_IB_Stocks_Discover verifyIBStocksDiscover;



    @Test(description = " = 1")
    public void verifyIBStocksDiscover() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyIBStocksDiscover = new ASA_16359_IB_Stocks_Discover(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_IB_Stocks_Discover",scriptname);
            verifyIBStocksDiscover.verifyIBStocksDiscover();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_IB_Stocks_Discover",
                    "Error on Verify_IB_Stocks_Discover: /n" + e.getMessage());
            e.printStackTrace();

        }
    }





}
