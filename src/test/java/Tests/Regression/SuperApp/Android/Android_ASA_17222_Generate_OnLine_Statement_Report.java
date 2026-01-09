package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.GenerateReportsPage;
import Pages.Superapp.Android.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17222_Generate_OnLine_Statement_Report extends BaseTest {

    SuperAppLogin superapplogin;
    ReportManager ReportManager;
    GenerateReportsPage reportsPage;

    @Test(priority = 1)
    public void GenerateOnLineStatementReport() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        reportsPage = new GenerateReportsPage(driver);

        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Regression_ASA_17222_GenerateReport_OnlineStatement", scriptname);
            reportsPage.onlinestatment("Default")
                    .datePicker_Search_OnlineStatement();
            BaseTest.executionStatus="Success";
                      ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Online Statement Report",
                    "Error on GenerateOnline Statement Report: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}