package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Pages.Superapp.SanityPages.ASA_17576_Functionality_ActiveAlert;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17206_validate_Delete_Alert_functionality extends BaseTest {
    Report.ReportManager ReportManager;
    AlertPage alertPage;
    Footer footer;
    DiscoverPage discoverPage;
    SaudiMarketPage saudiMarketPage;
    ASA_17576_Functionality_ActiveAlert functionalityActiveAlert;
    MarketsPage marketsPage;
    HomePage homePage;
    /* Clubbed Test Cases:
        1. Android_ASA_17227_CreateAlert_FromMarkets
     */

    @Test(description = "LB || Verify that user can View Tasi/Nomuc market details || Android View")
    public void verify_Validate_Delete_Alert_functionality() {
        String scriptname = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        alertPage = new AlertPage(driver);
        footer = new Footer(driver);
        discoverPage = new DiscoverPage(driver);
        homePage = new HomePage(driver);
               try {

            ReportManager.CreateResultFile("user_can_DELETE_Alert_details", scriptname);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSkipBtn()
                    .clickOnSaudiTab()
                    .verifyOnSaudiMarketTab()
                    .clickTasiTab()
                    .searchAndselect("1020");
            new SaudiMarketPage(driver).clickAlertIcon();
            new ASA_17576_Functionality_ActiveAlert(driver)
                    .create_NewAlert_MarketsPage()
                    .verify_DeletePageFunctionality();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "user_can_DELETE_Alert_details", "user_can_DELETE_Alert_details");
           // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
            //TODO:Clubbed Test Cases
            writeDatainExcel("Android_ASA_17227_CreateAlert_FromMarkets","Pass",scriptname);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "user can View Tasi/Nomuc market details",
                    "Error on user can View Tasi/Nomuc market details: /n" + e.getMessage());
            e.printStackTrace();
        }

    }

}
