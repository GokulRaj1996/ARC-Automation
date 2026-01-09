package Tests.Android.NewSanity;


import Pages.Superapp.Android.GenerateReportsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17549_Generate_Report_StockTransaction extends BaseTest {

    ReportManager ReportManager;
    GenerateReportsPage reportsPage;
    @Test(priority = 1)
    public void GenerateSecuritiesReport() {

        reportsPage = new GenerateReportsPage(driver);
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();

        try {
            ReportManager.CreateResultFile("Regression_Report_StockTransaction_ASA_17549", scriptname);
            reportsPage.localmarkettrans("Order_Search", "Default");
            BaseTest.executionStatus="Success";
            //  ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify StockTransaction Report",
                    "Error onVerify StockTransaction Report: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}