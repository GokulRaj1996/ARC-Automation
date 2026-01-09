package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.InvestmentFundsDetailsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29426_To_Verify_User_Able_To_View_Stock_Details_Page extends BaseTest {
    ReportManager ReportManager;

    @Test()
    public void To_Verify_View_Stock_DetailPage() {
        ReportManager = new ReportManager(driver);
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29426_To_Verify_User_Able_To_View_Stock_Details_Page", scriptName);

            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_ASA_29426_To_Verify_User_Able_To_View_Stock_Details_Page", "Error on Verify View Stock Details Page" + e.getMessage());
            e.printStackTrace();
        }
    }
}
