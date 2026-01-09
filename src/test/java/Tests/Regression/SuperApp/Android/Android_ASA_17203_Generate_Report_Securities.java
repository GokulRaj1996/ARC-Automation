package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.GenerateReportsPage;
import Pages.Superapp.Android.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17203_Generate_Report_Securities extends BaseTest {

    SuperAppLogin superapplogin;
    ReportManager ReportManager;
    GenerateReportsPage reportsPage;


    @Test(priority = 1)
    public void GenerateSecuritiesReport() {

        reportsPage = new GenerateReportsPage(driver);
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();

        try {
            Report.ReportManager.CreateResultFile("Regression_ASA_17203_generateReport_Securities", scriptname);
            reportsPage.localmarkettrans("Securities", "Default");
          // Report.ReportManager.navigatetoHome();
            Report.ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Verify Securities Report",
                    "Error on Generate Securitirs Report: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}