package Tests.Android.Sanity;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.HomePage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_23820_Mutual_Fund_Create_USD_Portfolio_Non_ARB_Customers_Check_when_NON_ARB_customer_create_portfolio extends BaseTest {
    Report.ReportManager ReportManager;
    HomePage homepage;
    DiscoverPage discoverPage;
    @Test(description = "||Superapp|| || Mutual Fund - Create USD Portfolio (Non-ARB Customers) || Check when NON-ARB customer create portfolio-- Android")
    public void verifyUSD_Portfolio_Non_ARB_Customers() {
        try {
            ReportManager = new ReportManager(driver);

            ReportManager.TestCaseExecutiveSummary();
            writeDatainExcel("","","");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify verifyUSD_Portfolio_Non_ARB_Customers", "Error verifyUSD_Portfolio_Non_ARB_Customers: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
