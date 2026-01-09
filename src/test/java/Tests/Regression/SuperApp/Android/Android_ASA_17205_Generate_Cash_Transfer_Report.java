package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.GenerateReportsPage;
import Pages.Superapp.Android.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17205_Generate_Cash_Transfer_Report extends BaseTest {

    SuperAppLogin superapplogin;
    ReportManager ReportManager;
    GenerateReportsPage reportsPage;


    @Test(priority = 1)
    public void GenerateCashTransferReport() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        reportsPage = new GenerateReportsPage(driver);

        String scriptname = this.getClass().getSimpleName();
        try {
            Report.ReportManager.CreateResultFile("Regression_ASA_17205_Geneate Report_CashTransfer", scriptname);
            reportsPage.cashtransfer("Cash_Transfer", "Default");
          //  ReportManager.navigatetoHome();
            BaseTest.executionStatus="Success";
            Report.ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Cash Transfer report",
                    "Error on Generate Cash Transfer report: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}