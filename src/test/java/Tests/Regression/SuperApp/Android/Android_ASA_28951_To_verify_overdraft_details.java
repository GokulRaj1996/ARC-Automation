package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Pages.Superapp.SanityPages.ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReport;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_28951_To_verify_overdraft_details extends BaseTest {

    SuperAppLogin superapplogin;
    ReportManager ReportManager;
    DiscoverPage discover;
    Footer footer;
    GenerateReportsPage reportsPage;
    ReportingsPage reportPage;


    ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReport generatereport;


    @Test(priority = 1)
    public void To_verify_overdraft_details() {
        superapplogin = new SuperAppLogin(driver);
        reportsPage = new GenerateReportsPage(driver);
        ReportManager = new ReportManager(driver);
        discover=new DiscoverPage(driver);
        reportPage=new ReportingsPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("To_verify_overdraft_details", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            discover.Click_DiscoverTab();
            discover.click_SM_Report();
            reportPage.clickOnMurabhaOverDraftUtilizationReport();
            reportPage.clickOnSearchButton();
          //  ReportManager.navigatetoHome();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "To_verify_overdraft_details", "To_verify_overdraft_details");
            //TODO:Clubbed Test Case:ASA-28936
            writeDatainExcel("Android_ASA_SP20_AM_Enhancement_Discover_Reporting","Pass",scriptname);
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Generate Gain Loss Report",
                    "Error on Generate Gain LossRepor: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}