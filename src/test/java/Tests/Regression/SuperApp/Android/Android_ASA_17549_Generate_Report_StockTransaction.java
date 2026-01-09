package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.GenerateReportsPage;
import Pages.Superapp.Android.SuperAppLogin;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17549_Generate_Report_StockTransaction extends BaseTest {

    ReportManager ReportManager;
    GenerateReportsPage reportsPage;
    @Test()
    public void GenerateSecuritiesReport() throws InterruptedException {

        reportsPage = new GenerateReportsPage(driver);
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        new TopBar(driver).checkAndDisableLiteMode();
        try {
            ReportManager.CreateResultFile("Android_ASA_17549_Report_StockTransaction_ASA_17549", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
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