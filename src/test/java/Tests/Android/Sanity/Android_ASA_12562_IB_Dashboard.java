package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_12562_IB_Dashboard;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

import org.testng.annotations.Test;

public class Android_ASA_12562_IB_Dashboard extends BaseTest{

    SuperAppLogin superapplogin;
    ReportManager ReportManager;
    

    ASA_12562_IB_Dashboard verifyIBDashboard;


    @Test(priority = 1)
    public void verifyIBDashboard() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyIBDashboard = new ASA_12562_IB_Dashboard(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_IB_Dashboard",scriptname);
            verifyIBDashboard.verifyIBDashboard();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_IB_Dashboard",
                    "Error on Verify_IB_Dashboard: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
