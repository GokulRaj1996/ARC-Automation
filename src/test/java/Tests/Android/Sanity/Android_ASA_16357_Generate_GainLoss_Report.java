package Tests.Android.Sanity;

import Pages.Superapp.Android.GenerateReportsPage;
import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReport;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_16357_Generate_GainLoss_Report extends BaseTest {

    SuperAppLogin superapplogin;
    ReportManager ReportManager;

    ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReport generatereport;


    @Test(priority = 1)
    public void mGenerateGainLossReport() {
        superapplogin = new SuperAppLogin(driver);

        ReportManager = new ReportManager(driver);
        generatereport = new ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReport(driver);

        String scriptname = this.getClass().getSimpleName();
        try {
            //generatereport.gainlossReport("Gain/Loss Report","Default");
            ReportManager.CreateResultFile("Regression_ASA_17221_GenerateReport_GainLoss", scriptname);
            new GenerateReportsPage(driver).clickgainlossReport()
                    .selectFilter("Default")
                    .selectPortfolio()
                    .datePicker()
                    .clickSearchBtn("GainLoss_Report");
            BaseTest.executionStatus="Success";
           // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Generate Gain Loss Report",
                    "Error on Generate Gain LossRepor: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
