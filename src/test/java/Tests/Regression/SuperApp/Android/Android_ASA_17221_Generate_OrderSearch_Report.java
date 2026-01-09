package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.GenerateReportsPage;
import Pages.Superapp.Android.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17221_Generate_OrderSearch_Report extends BaseTest {

    SuperAppLogin superapplogin;
    ReportManager ReportManager;
    GenerateReportsPage reportsPage;


    @Test(priority = 1)
    public void GenerateOrderScarchReport() {

        reportsPage = new GenerateReportsPage(driver);
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();

        try {
            ReportManager.CreateResultFile("Regression_ASA_17221_GenerateReport_OrderSearch", scriptname);
            reportsPage.ordersearch("Order_Search", "Default");
          BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Order Search Report",
                    "Error on Generate Order Search Report: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}