package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.GenerateReportsPage;
import Pages.Superapp.SanityPages.ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReport;
import Pages.Superapp.Android.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17223_Generate_GainLoss_Report extends BaseTest {

    SuperAppLogin superapplogin;
    ReportManager ReportManager;
    Footer footer;
    GenerateReportsPage reportsPage;


    ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReport generatereport;


    @Test(priority = 1)
    public void GenerateGainLossReport() {
        superapplogin = new SuperAppLogin(driver);
        reportsPage = new GenerateReportsPage(driver);
        ReportManager = new ReportManager(driver);

        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Regression_ASA_17221_GenerateReport_GainLoss", scriptname);
            reportsPage.clickgainlossReport()
                    .selectFilter("Default")
                    .selectPortfolio()
                    .datePicker()
                    .clickSearchBtn("GainLoss_Report");
          //  ReportManager.navigatetoHome();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
            //TODO:Clubbed Test Case:ASA-28936
            writeDatainExcel("Android_ASA_28936_SP20_AM_Enhancement_Discover_Reporting","Pass",scriptname);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Generate Gain Loss Report",
                    "Error on Generate Gain LossRepor: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}