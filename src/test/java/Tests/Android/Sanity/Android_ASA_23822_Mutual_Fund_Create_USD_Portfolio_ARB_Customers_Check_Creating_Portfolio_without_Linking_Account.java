package Tests.Android.Sanity;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.HomePage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_23822_Mutual_Fund_Create_USD_Portfolio_ARB_Customers_Check_Creating_Portfolio_without_Linking_Account extends BaseTest {
    Report.ReportManager ReportManager;
    HomePage homepage;
    DiscoverPage discoverPage;
    @Test(description = "||Superapp|| || Mutual Fund - Create USD Portfolio (ARB Customers) || Check Creating Portfolio without Linking Account-- Android")
    public void verifyUSD_Portfolio_ARB_Customers() {
        try {
            ReportManager = new ReportManager(driver);

            ReportManager.TestCaseExecutiveSummary();
            writeDatainExcel("","","");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Create USD Portfolio (ARB Customers)", "Error Create USD Portfolio (ARB Customers): /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
